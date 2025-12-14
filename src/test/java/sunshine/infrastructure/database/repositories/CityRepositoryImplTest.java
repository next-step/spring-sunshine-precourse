package sunshine.infrastructure.database.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import sunshine.domain.models.City;
import sunshine.infrastructure.database.entities.CityEntity;

@DataJpaTest
@Import(CityRepositoryAdapter.class)
@TestPropertySource(properties = {"spring.flyway.enabled=false"})
class CityRepositoryImplTest {

    @Autowired
    private CityRepositoryAdapter cityRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByName_존재하는_도시_조회() {
        CityEntity entity = new CityEntity("Seoul", 37.5665, 126.9780);
        entityManager.persistAndFlush(entity);

        Optional<City> found = cityRepository.findByName("Seoul");

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Seoul");
        assertThat(found.get().getLatitude()).isEqualTo(37.5665);
    }

    @Test
    void findByName_존재하지_않는_도시_조회() {
        Optional<City> found = cityRepository.findByName("Unknown");

        assertThat(found).isEmpty();
    }
}


