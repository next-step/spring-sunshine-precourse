package sunshine.api.controller.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import sunshine.api.controller.vo.City;
import sunshine.external.dto.OpenMeteoResDTO;

@NoArgsConstructor
@Setter
@Getter
public class WeatherResDTO {

    private String reportContent;

    public WeatherResDTO(City city, OpenMeteoResDTO.OpenMeteoCurrent openMeteoCurrent) {
        this.reportContent = String.format("현재 %s의 기온은 %s도, 체감온도는 %s도, 습도는 %s, 날씨상태는 %s 입니다",
                city.getName(),
                openMeteoCurrent.getTemperature_2m(),
                openMeteoCurrent.getApparent_temperature(),
                openMeteoCurrent.getRelative_humidity_2m(),
                openMeteoCurrent.getWeather_code());
    }
}
