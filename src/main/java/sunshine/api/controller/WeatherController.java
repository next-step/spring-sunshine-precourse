package sunshine.api.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import sunshine.api.controller.dto.WeatherReqDTO;
import sunshine.api.controller.dto.WeatherResDTO;
import sunshine.api.service.service.WeatherService;

@AllArgsConstructor
@RestController("/weather")
public class WeatherController {

    private WeatherService weatherService;

    @PostMapping("/v1")
    public WeatherResDTO getWeather(@RequestBody WeatherReqDTO weatherReqDTO) {
        return weatherService.getWeather(weatherReqDTO);
    }
}
