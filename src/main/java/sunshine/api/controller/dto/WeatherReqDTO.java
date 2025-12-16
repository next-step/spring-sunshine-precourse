package sunshine.api.controller.dto;

import lombok.Getter;

@Getter
public class WeatherReqDTO {

    private String country;
    private boolean reuseSummary;
}
