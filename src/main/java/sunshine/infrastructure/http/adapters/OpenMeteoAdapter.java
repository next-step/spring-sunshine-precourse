package sunshine.infrastructure.http.adapters;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import sunshine.domain.models.Weather;
import sunshine.domain.ports.WeatherApiPort;
import sunshine.infrastructure.http.adapters.dto.OpenMeteoResponse;

@Component
public class OpenMeteoAdapter implements WeatherApiPort {

    private final WebClient webClient;

    public OpenMeteoAdapter(WebClient webClient) {
        this.webClient = webClient;
    }

    @Override
    public Mono<Weather> getWeather(Double latitude, Double longitude) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/forecast")
                        .queryParam("latitude", latitude)
                        .queryParam("longitude", longitude)
                        .queryParam("current", "temperature_2m,apparent_temperature,weather_code,relative_humidity_2m,wind_speed_10m")
                        .build())
                .retrieve()
                .bodyToMono(OpenMeteoResponse.class)
                .map(this::toWeather);
    }

    private Weather toWeather(OpenMeteoResponse response) {
        OpenMeteoResponse.CurrentWeather current = response.getCurrent();
        return new Weather(
                current.getTemperature2m(),
                current.getApparentTemperature(),
                current.getWeatherCode(),
                current.getRelativeHumidity2m(),
                current.getWindSpeed10m());
    }
}


