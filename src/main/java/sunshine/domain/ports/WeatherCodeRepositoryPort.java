package sunshine.domain.ports;

import java.util.Optional;
import sunshine.domain.models.WeatherCode;

public interface WeatherCodeRepositoryPort {

    Optional<WeatherCode> findByCode(Integer code);
}


