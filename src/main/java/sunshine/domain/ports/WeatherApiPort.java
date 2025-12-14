package sunshine.domain.ports;

import reactor.core.publisher.Mono;
import sunshine.domain.models.Weather;

public interface WeatherApiPort {

    Mono<Weather> getWeather(Double latitude, Double longitude);
}


