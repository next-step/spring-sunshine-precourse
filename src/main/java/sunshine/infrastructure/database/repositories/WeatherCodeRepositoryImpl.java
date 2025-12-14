package sunshine.infrastructure.database.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sunshine.infrastructure.database.entities.WeatherCodeEntity;

@Repository
interface WeatherCodeJpaRepository extends JpaRepository<WeatherCodeEntity, Integer> {

    Optional<WeatherCodeEntity> findByCode(Integer code);
}


