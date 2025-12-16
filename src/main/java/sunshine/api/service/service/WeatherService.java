package sunshine.api.service.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import sunshine.external.service.LLMSummery;
import sunshine.external.service.WeatherClient;
import sunshine.api.controller.vo.City;
import sunshine.external.dto.OpenMeteoResDTO;
import sunshine.api.controller.dto.WeatherReqDTO;
import sunshine.api.controller.dto.WeatherResDTO;

@Slf4j
@Service
public class WeatherService {

    private final WeatherClient weatherClient;
    private final LLMSummery llmSummery;

    public WeatherService(WeatherClient weatherClient, LLMSummery llmSummery) {
        this.weatherClient = weatherClient;
        this.llmSummery = llmSummery;
    }

    public WeatherResDTO getWeather(WeatherReqDTO weatherReqDTO) {

        City city = new City(weatherReqDTO.getCountry());

        OpenMeteoResDTO.OpenMeteoCurrent openMeteoCurrent = weatherClient.fetchCurrent(city);

        if (weatherReqDTO.isReuseSummary()) {
            WeatherResDTO weatherResDTO = new WeatherResDTO(city, openMeteoCurrent);
            return weatherResDTO;
        } else {
            return getWeatherByLLM(city, openMeteoCurrent);
        }
    }

    private WeatherResDTO getWeatherByLLM(City city, OpenMeteoResDTO.OpenMeteoCurrent openMeteoCurrent) {
        log.info("");
        return llmSummery.getWeatherByLLM(city, openMeteoCurrent);
    }
}
