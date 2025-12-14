package sunshine.presentations.controllers;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;
import sunshine.domain.services.WeatherService;
import sunshine.presentations.dto.WeatherRequest;
import sunshine.presentations.dto.WeatherResponse;
import sunshine.presentations.mappers.WeatherMapper;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
    public Mono<ResponseEntity<WeatherResponse>> getWeather(
            @Valid @RequestParam String cityName) {
        WeatherRequest request = new WeatherRequest(cityName);
        return weatherService.getWeather(request.getCityName())
                .map(WeatherMapper::toResponse)
                .map(ResponseEntity::ok);
    }
}


