package sunshine.domain.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import sunshine.domain.exception.CityNotFoundException;
import sunshine.domain.models.City;
import sunshine.domain.models.Weather;
import sunshine.domain.models.WeatherCode;
import sunshine.domain.ports.CityRepositoryPort;
import sunshine.domain.ports.WeatherApiPort;
import sunshine.domain.ports.WeatherCodeRepositoryPort;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @Mock
    private CityRepositoryPort cityRepositoryPort;

    @Mock
    private WeatherCodeRepositoryPort weatherCodeRepositoryPort;

    @Mock
    private WeatherApiPort weatherApiPort;

    @InjectMocks
    private WeatherService weatherService;

    private City city;
    private WeatherCode weatherCode;
    private Weather weather;

    @BeforeEach
    void setUp() {
        city = new City("Seoul", 37.5665, 126.9780);
        weatherCode = new WeatherCode(0, "맑음");
        weather = new Weather(20.5, 18.3, 0, 65, 5.7);
    }

    @Test
    void getWeather_정상_조회() {
        when(cityRepositoryPort.findByName("Seoul"))
                .thenReturn(Optional.of(city));
        when(weatherApiPort.getWeather(any(), any()))
                .thenReturn(Mono.just(weather));
        when(weatherCodeRepositoryPort.findByCode(0))
                .thenReturn(Optional.of(weatherCode));

        var result = weatherService.getWeather("Seoul").block();

        assertThat(result).isNotNull();
        assertThat(result.getCityName()).isEqualTo("Seoul");
        assertThat(result.getTemperature()).isEqualTo(20.5);
        assertThat(result.getSummary()).contains("Seoul");
    }

    @Test
    void getWeather_존재하지_않는_도시() {
        when(cityRepositoryPort.findByName("Unknown"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> weatherService.getWeather("Unknown").block())
                .isInstanceOf(CityNotFoundException.class);
    }
}


