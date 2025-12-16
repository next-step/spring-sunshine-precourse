package sunshine.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import sunshine.controller.Weather;
import sunshine.infra.OpenMeteoClient;
import sunshine.model.WeatherSummary;
import sunshine.model.UsageInfo;
import sunshine.service.GeocodingService.LocationInfo;

/**
 * 날씨 정보 조회 비즈니스 로직 Service
 */
@Service
public class SunshineService {

    private static final Logger logger = LoggerFactory.getLogger(SunshineService.class);
    
    private final OpenMeteoClient openMeteoClient;
    private final GeocodingService geocodingService;
    private final AiSummaryService aiSummaryService;
    private final ClothingRecommendationService clothingService;

    public SunshineService(OpenMeteoClient openMeteoClient, GeocodingService geocodingService,
                          AiSummaryService aiSummaryService, ClothingRecommendationService clothingService) {
        this.openMeteoClient = openMeteoClient;
        this.geocodingService = geocodingService;
        this.aiSummaryService = aiSummaryService;
        this.clothingService = clothingService;
    }

    /**
     * 위치 이름으로 날씨 정보 조회 (도시, 권역, 구/동 지원)
     *
     * @param location 위치명
     * @param useCache 캐시 사용 여부
     * @return 날씨 요약 정보
     */
    public WeatherSummary getWeatherSummary(String location, boolean useCache) {
        // 기본 날씨 정보 조회
        Weather weather = getWeatherByCity(location);
        
        // AI 요약 생성
        var summaryResult = aiSummaryService.generateSummary(weather, useCache);
        
        // 복장 추천
        String clothingRecommendation = clothingService.recommendClothing(
            weather.getTemperature(), weather.getApparentTemperature(), 
            weather.getSkyCondition(), weather.getWindSpeed(), weather.getHumidity(), weather.isNeedsUmbrella());
        
        // 사용량 정보
        boolean actualFromCache = summaryResult.getResponse() == null;
        UsageInfo usageInfo = aiSummaryService.getUsageInfo(weather, actualFromCache, summaryResult.getResponse());
        
        // 로깅
        logUsage(weather.getCity(), usageInfo, actualFromCache);
        
        return new WeatherSummary(weather.getCity(), weather.getTemperature(), weather.getApparentTemperature(),
                weather.getSkyCondition(), weather.getHumidity(), weather.getWindSpeed(),
                summaryResult.getSummary(), clothingRecommendation, weather.isNeedsUmbrella(), actualFromCache, usageInfo);
    }
    
    /**
     * 기존 메서드 호환성 유지
     */
    public Weather getWeatherByCity(String city) {
        LocationInfo locationInfo = geocodingService.getLocationInfo(city);
        Weather weather = openMeteoClient.getCurrentWeather(
            locationInfo.getLatitude(), locationInfo.getLongitude(), locationInfo.getDisplayName());
        
        // 기본 API 로깅
        logger.info("=== Basic Weather API Call ===\n" +
                   "Location: {}\n" +
                   "Temperature: {}°C\n" +
                   "Sky Condition: {}\n" +
                   "==============================",
                   locationInfo.getDisplayName(), weather.getTemperature(), weather.getSkyCondition());
        
        return weather;
    }

    /**
     * 여러 위치의 날씨 요약 정보 조회
     *
     * @param locations 쉼표로 구분된 위치 목록
     * @param useCache 캐시 사용 여부
     * @return 날씨 요약 정보 리스트
     */
    public List<WeatherSummary> getWeatherSummariesForLocations(String locations, boolean useCache) {
        return Arrays.stream(locations.split(","))
                .map(String::trim)
                .filter(location -> !location.isEmpty())
                .map(location -> getWeatherSummary(location, useCache))
                .collect(Collectors.toList());
    }
    
    /**
     * 기존 메서드 호환성 유지
     */
    public List<Weather> getWeatherForCities(String cities) {
        return Arrays.stream(cities.split(","))
                .map(String::trim)
                .filter(city -> !city.isEmpty())
                .map(this::getWeatherByCity)
                .collect(Collectors.toList());
    }
    
    private void logUsage(String location, UsageInfo usageInfo, boolean fromCache) {
        if (fromCache) {
            logger.info("=== Weather API Usage (CACHED) ===\n" +
                       "Location: {}\n" +
                       "Cache Hit: true\n" +
                       "Cost: $0.00 (cached)",
                       location);
        } else {
            logger.info("=== Weather API Usage (NEW REQUEST) ===\n" +
                       "Location: {}\n" +
                       "Input Tokens: {}\n" +
                       "Output Tokens: {}\n" +
                       "Total Tokens: {}\n" +
                       "Model: {}\n" +
                       "Estimated Cost: ${:.6f}\n" +
                       "======================================",
                       location, usageInfo.getInputTokens(), usageInfo.getOutputTokens(),
                       usageInfo.getTotalTokens(), usageInfo.getModelName(), 
                       usageInfo.getEstimatedCost());
        }
    }
    
    public void setCacheEnabled(boolean enabled) {
        aiSummaryService.setCacheEnabled(enabled);
    }
}
