package sunshine.external.dto;

import lombok.Getter;
import lombok.ToString;

@Getter
public class OpenMeteoResDTO {
    private double latitude;
    private double longitude;

    private OpenMeteoCurrent current;

    @Getter
    public static class OpenMeteoCurrent {

        private String apparent_temperature;
        private String relative_humidity_2m;
        private String weather_code;
        private String temperature_2m;
    }
}
