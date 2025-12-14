package sunshine.presentations.dto;

import jakarta.validation.constraints.NotBlank;

public class WeatherRequest {

    @NotBlank(message = "도시 이름은 필수입니다.")
    private String cityName;

    public WeatherRequest() {
    }

    public WeatherRequest(String cityName) {
        this.cityName = cityName;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }
}


