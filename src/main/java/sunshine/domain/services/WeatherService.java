package sunshine.domain.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;
import sunshine.domain.exception.CityNotFoundException;
import sunshine.domain.exception.WeatherCodeNotFoundException;
import sunshine.domain.models.City;
import sunshine.domain.models.Weather;
import sunshine.domain.models.WeatherCode;
import sunshine.domain.ports.CityRepositoryPort;
import sunshine.domain.ports.WeatherApiPort;
import sunshine.domain.ports.WeatherCodeRepositoryPort;

@Service
@Transactional(readOnly = true)
public class WeatherService {

    private final CityRepositoryPort cityRepositoryPort;
    private final WeatherCodeRepositoryPort weatherCodeRepositoryPort;
    private final WeatherApiPort weatherApiPort;

    public WeatherService(CityRepositoryPort cityRepositoryPort,
            WeatherCodeRepositoryPort weatherCodeRepositoryPort,
            WeatherApiPort weatherApiPort) {
        this.cityRepositoryPort = cityRepositoryPort;
        this.weatherCodeRepositoryPort = weatherCodeRepositoryPort;
        this.weatherApiPort = weatherApiPort;
    }

    public Mono<WeatherResult> getWeather(String cityName) {
        City city = findCityByName(cityName);
        return weatherApiPort.getWeather(city.getLatitude(), city.getLongitude())
                .map(weather -> createWeatherResult(city, weather));
    }

    private City findCityByName(String cityName) {
        return cityRepositoryPort.findByName(cityName)
                .orElseThrow(() -> new CityNotFoundException(
                        "도시를 찾을 수 없습니다: " + cityName));
    }

    private WeatherResult createWeatherResult(City city, Weather weather) {
        String weatherDescription = getWeatherDescription(weather.getWeatherCode());
        String summary = createSummary(city.getName(),
                weather.getTemperature(), weather.getWindSpeed(), weatherDescription);
        return new WeatherResult(city.getName(), weather.getTemperature(),
                weather.getApparentTemperature(), weatherDescription,
                weather.getHumidity(), summary);
    }

    private String getWeatherDescription(Integer weatherCode) {
        WeatherCode code = weatherCodeRepositoryPort.findByCode(weatherCode)
                .orElseThrow(() -> new WeatherCodeNotFoundException(
                        "날씨 코드를 찾을 수 없습니다: " + weatherCode));
        return code.getDescription();
    }

    private String createSummary(String cityName, Double temperature,
            Double windSpeed, String weatherDescription) {
        return String.format("현재 %s의 기온은 %.1f°C 이며, 풍속은 %.1fm/s 입니다. 날씨는 %s입니다.",
                cityName, temperature, windSpeed, weatherDescription);
    }

    public static class WeatherResult {

        private final String cityName;
        private final Double temperature;
        private final Double apparentTemperature;
        private final String weatherDescription;
        private final Integer humidity;
        private final String summary;

        public WeatherResult(String cityName, Double temperature,
                Double apparentTemperature, String weatherDescription,
                Integer humidity, String summary) {
            this.cityName = cityName;
            this.temperature = temperature;
            this.apparentTemperature = apparentTemperature;
            this.weatherDescription = weatherDescription;
            this.humidity = humidity;
            this.summary = summary;
        }

        public String getCityName() {
            return cityName;
        }

        public Double getTemperature() {
            return temperature;
        }

        public Double getApparentTemperature() {
            return apparentTemperature;
        }

        public String getWeatherDescription() {
            return weatherDescription;
        }

        public Integer getHumidity() {
            return humidity;
        }

        public String getSummary() {
            return summary;
        }
    }
}


