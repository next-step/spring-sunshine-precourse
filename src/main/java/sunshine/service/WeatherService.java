package sunshine.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import sunshine.domain.City;
import sunshine.domain.WeatherInfo;
import sunshine.dto.OpenMeteoResponse;
import sunshine.dto.WeatherResponse;

@Service
public class WeatherService {
    private final RestTemplate restTemplate;
    private final CityService cityService;

    public WeatherService(RestTemplate restTemplate, CityService cityService) {
        this.restTemplate = restTemplate;
        this.cityService = cityService;
    }

    public WeatherResponse getWeather(String cityName) {
        City city = cityService.findByName(cityName);
        OpenMeteoResponse response = fetchWeatherData(city);
        return createWeatherResponse(city, response.getCurrentWeather());
    }

    private OpenMeteoResponse fetchWeatherData(City city) {
        String url = buildApiUrl(city);
        OpenMeteoResponse response = restTemplate.getForObject(url, OpenMeteoResponse.class);
        validateResponse(response);
        return response;
    }

    private String buildApiUrl(City city) {
        return String.format(
            "https://api.open-meteo.com/v1/forecast?latitude=%f&longitude=%f&current=temperature_2m,apparent_temperature,relative_humidity_2m,weather_code",
            city.latitude, city.longitude
        );
    }

    private void validateResponse(OpenMeteoResponse response) {
        if (response == null || response.getCurrentWeather() == null) 
            throw new RuntimeException("날씨 정보를 가져올 수 없습니다.");
    }

    private WeatherResponse createWeatherResponse(City city, OpenMeteoResponse.Current current) {
        WeatherInfo weatherInfo = new WeatherInfo(current.getTemperature(), current.getApparentTemperature(), 
                                                 current.getHumidity(), current.getWeatherCode());
        String summary = weatherInfo.generateSummary(city.name);
        return new WeatherResponse(city.name, summary);
    }




}