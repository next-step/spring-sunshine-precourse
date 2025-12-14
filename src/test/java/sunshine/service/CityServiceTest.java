package sunshine.service;

import org.junit.jupiter.api.Test;
import sunshine.domain.City;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CityServiceTest {
    private final CityService cityService = new CityService();

    @Test
    void 서울_도시_정보를_반환한다() {
        City city = cityService.findByName("Seoul");
        
        assertThat(city.name).isEqualTo("Seoul");
        assertThat(city.latitude).isEqualTo(37.5665);
        assertThat(city.longitude).isEqualTo(126.9780);
    }

    @Test
    void 도쿄_도시_정보를_반환한다() {
        City city = cityService.findByName("Tokyo");
        
        assertThat(city.name).isEqualTo("Tokyo");
        assertThat(city.latitude).isEqualTo(35.6762);
        assertThat(city.longitude).isEqualTo(139.6503);
    }

    @Test
    void 지원하지_않는_도시는_예외를_발생시킨다() {
        assertThatThrownBy(() -> cityService.findByName("Busan"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("지원하지 않는 도시입니다: Busan");
    }
}