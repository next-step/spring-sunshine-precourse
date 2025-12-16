package sunshine.external.service;

import sunshine.api.controller.vo.City;
import sunshine.external.dto.OpenMeteoResDTO;

public interface WeatherClient {
    OpenMeteoResDTO.OpenMeteoCurrent fetchCurrent(City city);
}
