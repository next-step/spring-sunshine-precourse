package sunshine.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class GeocodingService {
    
    private final RestTemplate restTemplate;
    private static final String GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/search";

    public GeocodingService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public LocationInfo getLocationInfo(String location) {
        if (isCoordinateFormat(location)) {
            return parseCoordinates(location);
        }
        return searchByName(location);
    }

    private boolean isCoordinateFormat(String location) {
        return location.matches("^-?\\d+\\.\\d+,-?\\d+\\.\\d+$");
    }

    private LocationInfo parseCoordinates(String coordinates) {
        String[] parts = coordinates.split(",");
        double latitude = Double.parseDouble(parts[0]);
        double longitude = Double.parseDouble(parts[1]);
        String displayName = String.format("%.4f, %.4f", latitude, longitude);
        return new LocationInfo(displayName, latitude, longitude, "", "");
    }

    private LocationInfo searchByName(String cityName) {
        String enhancedQuery = enhanceSearchQuery(cityName);
        String url = UriComponentsBuilder.fromHttpUrl(GEOCODING_URL)
                .queryParam("name", enhancedQuery)
                .queryParam("count", 10)
                .queryParam("language", "ko")
                .queryParam("format", "json")
                .toUriString();

        try {
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            JsonNode results = response.get("results");
            
            if (results != null && results.size() > 0) {
                JsonNode bestMatch = findBestMatch(results, cityName);
                return createLocationInfo(bestMatch);
            }
        } catch (Exception e) {
            // Enhanced query failed, try original
        }
        
        return searchWithOriginalQuery(cityName);
    }

    private String enhanceSearchQuery(String cityName) {
        if (isKoreanText(cityName)) {
            return cityName + " 대한민국";
        }
        return cityName + " South Korea";
    }
    
    private boolean isKoreanText(String text) {
        return text.matches(".*[ㄱ-ㅣ가-힣].*");
    }

    private LocationInfo searchWithOriginalQuery(String cityName) {
        String url = UriComponentsBuilder.fromHttpUrl(GEOCODING_URL)
                .queryParam("name", cityName)
                .queryParam("count", 10)
                .queryParam("language", "ko")
                .queryParam("format", "json")
                .toUriString();

        try {
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            JsonNode results = response.get("results");
            
            if (results == null || results.size() == 0) {
                throw new IllegalArgumentException("도시를 찾을 수 없습니다: " + cityName);
            }
            
            JsonNode bestMatch = findBestMatch(results, cityName);
            return createLocationInfo(bestMatch);
        } catch (Exception e) {
            throw new RuntimeException("위치 정보를 가져오는데 실패했습니다: " + cityName, e);
        }
    }

    private JsonNode findBestMatch(JsonNode results, String searchTerm) {
        JsonNode koreanMatch = findKoreanMatch(results);
        if (koreanMatch != null) {
            return koreanMatch;
        }
        return results.get(0);
    }

    private JsonNode findKoreanMatch(JsonNode results) {
        for (JsonNode result : results) {
            if (isKoreanLocation(result)) {
                return result;
            }
        }
        return null;
    }

    private boolean isKoreanLocation(JsonNode location) {
        String country = location.has("country") ? location.get("country").asText() : "";
        String countryCode = location.has("country_code") ? location.get("country_code").asText() : "";
        return "South Korea".equals(country) || "KR".equals(countryCode) || 
               "대한민국".equals(country) || "한국".equals(country);
    }

    private LocationInfo createLocationInfo(JsonNode location) {
        double latitude = location.get("latitude").asDouble();
        double longitude = location.get("longitude").asDouble();
        String name = location.get("name").asText();
        String country = location.has("country") ? location.get("country").asText() : "";
        String admin1 = location.has("admin1") ? location.get("admin1").asText() : "";
        return new LocationInfo(name, latitude, longitude, country, admin1);
    }

    public static class LocationInfo {
        private final String name;
        private final double latitude;
        private final double longitude;
        private final String country;
        private final String region;

        public LocationInfo(String name, double latitude, double longitude, String country, String region) {
            this.name = name;
            this.latitude = latitude;
            this.longitude = longitude;
            this.country = country;
            this.region = region;
        }

        public String getName() { return name; }
        public double getLatitude() { return latitude; }
        public double getLongitude() { return longitude; }
        public String getCountry() { return country; }
        public String getRegion() { return region; }
        
        public String getDisplayName() {
            if (!region.isEmpty() && !country.isEmpty()) {
                return String.format("%s, %s, %s", name, region, country);
            } else if (!country.isEmpty()) {
                return String.format("%s, %s", name, country);
            }
            return name;
        }
    }
}