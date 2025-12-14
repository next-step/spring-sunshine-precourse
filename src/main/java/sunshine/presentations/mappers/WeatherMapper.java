package sunshine.presentations.mappers;

import sunshine.domain.services.WeatherService.WeatherResult;
import sunshine.presentations.dto.WeatherResponse;

public class WeatherMapper {

    public static WeatherResponse toResponse(WeatherResult result) {
        return new WeatherResponse(
                result.getCityName(),
                result.getTemperature(),
                result.getApparentTemperature(),
                result.getWeatherDescription(),
                result.getHumidity(),
                result.getSummary());
    }
}


