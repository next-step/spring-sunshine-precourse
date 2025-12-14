package sunshine.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import sunshine.dto.WeatherResponse;
import sunshine.service.WeatherService;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WeatherController.class)
class WeatherControllerTest {
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private WeatherService weatherService;

    @Test
    void 날씨_조회_API가_정상_응답한다() throws Exception {
        WeatherResponse response = new WeatherResponse("Seoul",
            "현재 Seoul의 기온은 15.0°C(체감 13.5°C)입니다. 날씨는 맑음이며, 습도는 65%입니다.");
        
        when(weatherService.getWeather("Seoul")).thenReturn(response);

        mockMvc.perform(get("/api/weather/Seoul"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.city").value("Seoul"))
            .andExpect(jsonPath("$.summary").value(response.getSummary()));
    }

    @Test
    void 지원하지_않는_도시_요청시_400_응답한다() throws Exception {
        when(weatherService.getWeather("Busan"))
            .thenThrow(new IllegalArgumentException("지원하지 않는 도시입니다: Busan"));

        mockMvc.perform(get("/api/weather/Busan"))
            .andExpect(status().isBadRequest());
    }

    @Test
    void 서버_오류_발생시_500_응답한다() throws Exception {
        when(weatherService.getWeather("Seoul"))
            .thenThrow(new RuntimeException("날씨 정보를 가져올 수 없습니다."));

        mockMvc.perform(get("/api/weather/Seoul"))
            .andExpect(status().isInternalServerError());
    }
}