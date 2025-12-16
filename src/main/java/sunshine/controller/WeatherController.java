package sunshine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import sunshine.dto.WeatherResponse;
import sunshine.service.ClothesRecommendService;
import sunshine.service.WeatherService;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;
    @Autowired
    private ClothesRecommendService clothesRecommendService;

    /**
     * 도시명으로 날씨를 조회한다
     *
     * @param city 도시명
     * @return 날씨 정보
     */
    @GetMapping
    public ResponseEntity<String> getWeather(@RequestParam String city) {
        WeatherResponse response = weatherService.getWeather(city);
        String recommand = clothesRecommendService.getClothesRecommend(response.getSummary());
        return ResponseEntity.ok(recommand);
    }
}
