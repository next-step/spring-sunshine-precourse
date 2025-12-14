package sunshine.presentations.controllers;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;
import sunshine.domain.services.WeatherService;
import sunshine.domain.services.WeatherService.WeatherResult;

@WebFluxTest(WeatherController.class)
class WeatherControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private WeatherService weatherService;

    @Test
    void getWeather_정상_요청() {
        WeatherResult result = new WeatherResult(
                "Seoul", 20.5, 18.3, "맑음", 65, "요약");
        when(weatherService.getWeather("Seoul"))
                .thenReturn(Mono.just(result));

        webTestClient.get()
                .uri("/api/weather?cityName=Seoul")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.cityName").isEqualTo("Seoul")
                .jsonPath("$.temperature").isEqualTo(20.5);
    }

    @Test
    void getWeather_도시_이름_누락() {
        webTestClient.get()
                .uri("/api/weather")
                .exchange()
                .expectStatus().isBadRequest();
    }
}


