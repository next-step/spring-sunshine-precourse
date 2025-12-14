package sunshine.domain.ports;

import java.util.Optional;
import sunshine.domain.models.City;

public interface CityRepositoryPort {

    Optional<City> findByName(String name);
}


