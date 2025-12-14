package sunshine.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CityTest {
    @Test
    void 도시_객체가_정상적으로_생성된다() {
        City city = new City("Seoul", 37.5665, 126.9780);
        
        assertThat(city.name).isEqualTo("Seoul");
        assertThat(city.latitude).isEqualTo(37.5665);
        assertThat(city.longitude).isEqualTo(126.9780);
    }

    @Test
    void 도시_필드는_final이다() throws Exception {
        var nameField = City.class.getField("name");
        var latitudeField = City.class.getField("latitude");
        var longitudeField = City.class.getField("longitude");
        
        assertThat(nameField.getModifiers()).isEqualTo(17); // public final
        assertThat(latitudeField.getModifiers()).isEqualTo(17); // public final
        assertThat(longitudeField.getModifiers()).isEqualTo(17); // public final
    }
}