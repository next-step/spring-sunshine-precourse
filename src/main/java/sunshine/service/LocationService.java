package sunshine.service;

import org.springframework.stereotype.Service;
import sunshine.model.LocationType;
import java.util.*;

@Service
public class LocationService {
    
    private static final Map<String, double[]> LOCATIONS = new HashMap<>() {{
        // 도시
        put("SEOUL", new double[]{37.5665, 126.9780});
        put("TOKYO", new double[]{35.6762, 139.6503});
        put("NEWYORK", new double[]{40.7128, -74.0060});
        put("PARIS", new double[]{48.8566, 2.3522});
        put("LONDON", new double[]{51.5074, -0.1278});
        
        // 서울 구별
        put("GANGNAM", new double[]{37.5172, 127.0473});
        put("JONGNO", new double[]{37.5735, 126.9788});
        put("MAPO", new double[]{37.5663, 126.9019});
        
        // 권역 (대표 좌표)
        put("SUDOGWON", new double[]{37.5665, 126.9780}); // 수도권
        put("YEONGNAM", new double[]{35.8714, 128.6014}); // 영남권
    }};
    
    private static final Map<String, LocationType> LOCATION_TYPES = new HashMap<>() {{
        put("SEOUL", LocationType.CITY);
        put("TOKYO", LocationType.CITY);
        put("NEWYORK", LocationType.CITY);
        put("PARIS", LocationType.CITY);
        put("LONDON", LocationType.CITY);
        put("GANGNAM", LocationType.DISTRICT);
        put("JONGNO", LocationType.DISTRICT);
        put("MAPO", LocationType.DISTRICT);
        put("SUDOGWON", LocationType.REGION);
        put("YEONGNAM", LocationType.REGION);
    }};

    public double[] getCoordinates(String location) {
        String normalizedLocation = location.toUpperCase().replaceAll("\\s+", "");
        return LOCATIONS.get(normalizedLocation);
    }

    public LocationType getLocationType(String location) {
        String normalizedLocation = location.toUpperCase().replaceAll("\\s+", "");
        return LOCATION_TYPES.getOrDefault(normalizedLocation, LocationType.CITY);
    }

    public boolean isValidLocation(String location) {
        String normalizedLocation = location.toUpperCase().replaceAll("\\s+", "");
        return LOCATIONS.containsKey(normalizedLocation);
    }

    public Set<String> getSupportedLocations() {
        return LOCATIONS.keySet();
    }
}