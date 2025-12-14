package sunshine.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;
import sunshine.domain.City;
import sunshine.dto.OpenMeteoResponse;
import sunshine.dto.WeatherResponse;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {
    @Mock
    private RestTemplate restTemplate;
    
    @Mock
    private CityService cityService;
    
    @InjectMocks
    private WeatherService weatherService;

    @Test
    void 날씨_정보를_정상적으로_반환한다() {
        City seoul = new City("Seoul", 37.5665, 126.9780);
        OpenMeteoResponse mockResponse = createMockResponse(15.0, 13.5, 65, 1);
        
        when(cityService.findByName("Seoul")).thenReturn(seoul);
        when(restTemplate.getForObject(any(String.class), eq(OpenMeteoResponse.class)))
            .thenReturn(mockResponse);

        WeatherResponse result = weatherService.getWeather("Seoul");

        assertThat(result.getCity()).isEqualTo("Seoul");
        assertThat(result.getSummary()).contains("Seoul", "15.0°C", "13.5°C", "구름", "65%");
    }

    @Test
    void API_응답이_null이면_예외를_발생시킨다() {
        City seoul = new City("Seoul", 37.5665, 126.9780);
        
        when(cityService.findByName("Seoul")).thenReturn(seoul);
        when(restTemplate.getForObject(any(String.class), eq(OpenMeteoResponse.class)))
            .thenReturn(null);

        assertThatThrownBy(() -> weatherService.getWeather("Seoul"))
            .isInstanceOf(RuntimeException.class)
            .hasMessage("날씨 정보를 가져올 수 없습니다.");
    }

    private OpenMeteoResponse createMockResponse(double temp, double apparent, int humidity, int code) {
        OpenMeteoResponse response = new OpenMeteoResponse();
        OpenMeteoResponse.Current current = new OpenMeteoResponse.Current();
        current.setTemperature(temp);
        current.setApparentTemperature(apparent);
        current.setHumidity(humidity);
        current.setWeatherCode(code);
        
        // reflection을 사용하여 private 필드 설정
        try {
            var field = OpenMeteoResponse.class.getDeclaredField("currentWeather");
            field.setAccessible(true);
            field.set(response, current);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        
        return response;
    }
}