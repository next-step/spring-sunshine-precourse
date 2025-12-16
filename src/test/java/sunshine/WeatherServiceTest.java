package sunshine;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import sunshine.dto.WeatherResponse;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class WeatherServiceTest {

    @Autowired TestRestTemplate rest;

    @Test
    void getWeatherTest() {

        ResponseEntity<String> res = rest.getForEntity("/api/weather?city=seoul", String.class);
        System.out.println(res.getBody());
    }
}
