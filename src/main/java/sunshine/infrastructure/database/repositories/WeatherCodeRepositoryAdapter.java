package sunshine.infrastructure.database.repositories;

import java.util.Optional;
import org.springframework.stereotype.Component;
import sunshine.domain.models.WeatherCode;
import sunshine.domain.ports.WeatherCodeRepositoryPort;

@Component
public class WeatherCodeRepositoryAdapter implements WeatherCodeRepositoryPort {

    private final WeatherCodeJpaRepository weatherCodeJpaRepository;

    public WeatherCodeRepositoryAdapter(
            WeatherCodeJpaRepository weatherCodeJpaRepository) {
        this.weatherCodeJpaRepository = weatherCodeJpaRepository;
    }

    @Override
    public Optional<WeatherCode> findByCode(Integer code) {
        return weatherCodeJpaRepository.findByCode(code)
                .map(entity -> new WeatherCode(entity.getCode(),
                        entity.getDescription()));
    }
}


