package sunshine.infrastructure.database.repositories;

import java.util.Optional;
import org.springframework.stereotype.Component;
import sunshine.domain.models.City;
import sunshine.domain.ports.CityRepositoryPort;

@Component
public class CityRepositoryAdapter implements CityRepositoryPort {

    private final CityJpaRepository cityJpaRepository;

    public CityRepositoryAdapter(CityJpaRepository cityJpaRepository) {
        this.cityJpaRepository = cityJpaRepository;
    }

    @Override
    public Optional<City> findByName(String name) {
        return cityJpaRepository.findByName(name)
                .map(entity -> new City(entity.getName(),
                        entity.getLatitude(), entity.getLongitude()));
    }
}


