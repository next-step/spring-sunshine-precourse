package sunshine.infrastructure.database.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import sunshine.domain.models.WeatherCode;
import sunshine.infrastructure.database.entities.WeatherCodeEntity;

@DataJpaTest
@Import(WeatherCodeRepositoryAdapter.class)
@TestPropertySource(properties = {"spring.flyway.enabled=false"})
class WeatherCodeRepositoryImplTest {

    @Autowired
    private WeatherCodeRepositoryAdapter weatherCodeRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findByCode_존재하는_코드_조회() {
        WeatherCodeEntity entity = new WeatherCodeEntity(0, "맑음");
        entityManager.persistAndFlush(entity);

        Optional<WeatherCode> found = weatherCodeRepository.findByCode(0);

        assertThat(found).isPresent();
        assertThat(found.get().getDescription()).isEqualTo("맑음");
    }

    @Test
    void findByCode_존재하지_않는_코드_조회() {
        Optional<WeatherCode> found = weatherCodeRepository.findByCode(999);

        assertThat(found).isEmpty();
    }
}


