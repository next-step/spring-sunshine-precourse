package sunshine.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sunshine.service.SunshineService;
import sunshine.model.WeatherSummary;

import java.util.List;

@RestController
@RequestMapping("/api/v1/weather")
public class SunshineController {

    private final SunshineService sunshineService;

    public SunshineController(SunshineService sunshineService) {
        this.sunshineService = sunshineService;
    }

    /**
     * AI 요약과 복장 추천을 포함한 날씨 정보 조회
     *
     * @param location 위치명 (도시, 권역, 구/동) 또는 좌표 (37.5665,126.9780)
     * @param useCache 캐시 사용 여부 (기본값: true)
     * @return AI 요약과 복장 추천을 포함한 날씨 정보
     */
    @GetMapping("/summary/{location}")
    public ResponseEntity<WeatherSummary> getWeatherSummary(
            @PathVariable String location,
            @RequestParam(defaultValue = "true") boolean useCache) {
        WeatherSummary summary = sunshineService.getWeatherSummary(location, useCache);
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/summary/coord/{lat},{lon}")
    public ResponseEntity<WeatherSummary> getWeatherSummaryByCoord(
            @PathVariable double lat,
            @PathVariable double lon,
            @RequestParam(defaultValue = "true") boolean useCache) {
        String coordinates = lat + "," + lon;
        WeatherSummary summary = sunshineService.getWeatherSummary(coordinates, useCache);
        return ResponseEntity.ok(summary);
    }

    /**
     * 여러 위치의 AI 요약 날씨 정보 한 번에 조회
     *
     * @param locations 쉼표로 구분된 위치 목록 (예: Seoul,37.5665,126.9780,Gangnam)
     * @param useCache 캐시 사용 여부 (기본값: true)
     * @return AI 요약 날씨 정보 리스트
     */
    @GetMapping("/summary")
    public ResponseEntity<?> getWeatherSummariesForMultipleLocations(
            @RequestParam(required = false) String locations,
            @RequestParam(defaultValue = "true") boolean useCache) {

        if (locations == null || locations.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("위치 이름 또는 좌표를 입력해주세요. 예: ?locations=Seoul,37.5665,126.9780,Gangnam");
        }

        List<WeatherSummary> summaries = sunshineService.getWeatherSummariesForLocations(locations, useCache);
        return ResponseEntity.ok(summaries);
    }

    /**
     * 기본 날씨 정보 조회
     */
    @GetMapping("/{city}")
    public ResponseEntity<Weather> getWeather(@PathVariable String city) {
        Weather weather = sunshineService.getWeatherByCity(city);
        return ResponseEntity.ok(weather);
    }

    /**
     * 여러 도시의 날씨 정보 한 번에 조회
     */
    @GetMapping
    public ResponseEntity<?> getWeatherForMultipleCities(
            @RequestParam(required = false) String cities) {

        if (cities == null || cities.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("도시 이름을 입력해주세요. 예: ?cities=Seoul,Tokyo");
        }

        return ResponseEntity.ok(sunshineService.getWeatherForCities(cities));
    }

    /**
     * 캐시 설정 변경
     */
    @PostMapping("/cache")
    public ResponseEntity<String> setCacheEnabled(@RequestParam boolean enabled) {
        sunshineService.setCacheEnabled(enabled);
        return ResponseEntity.ok("캐시 설정이 " + (enabled ? "활성화" : "비활성화") + "되었습니다.");
    }

}