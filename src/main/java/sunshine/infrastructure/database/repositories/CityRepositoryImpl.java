package sunshine.infrastructure.database.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sunshine.infrastructure.database.entities.CityEntity;

@Repository
interface CityJpaRepository extends JpaRepository<CityEntity, Long> {

    Optional<CityEntity> findByName(String name);
}


