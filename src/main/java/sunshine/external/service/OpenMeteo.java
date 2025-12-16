package sunshine.external.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import sunshine.api.controller.vo.City;
import sunshine.external.dto.OpenMeteoResDTO;
import sunshine.exception.ExternalApiException;

@AllArgsConstructor
@Component
public class OpenMeteo implements WeatherClient {

    private final RestTemplate restTemplate;

    @Override
    public OpenMeteoResDTO.OpenMeteoCurrent fetchCurrent(City city) {

        try {
            double lat = city.getLatitude();
            double lon = city.getLongitude();
            String url = String.format(
                    "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&models=kma_seamless&current=apparent_temperature,relative_humidity_2m,weather_code,temperature_2m&timezone=auto&forecast_days=1",
                    lat, lon
            );
            OpenMeteoResDTO openMeteoResDTO = restTemplate.getForObject(url, OpenMeteoResDTO.class);

            if (openMeteoResDTO == null || openMeteoResDTO.getCurrent() == null) {
                throw new ExternalApiException();
            }

            return openMeteoResDTO.getCurrent();
        } catch (Exception e) {
            throw new ExternalApiException(e.getMessage());
        }
    }
}
