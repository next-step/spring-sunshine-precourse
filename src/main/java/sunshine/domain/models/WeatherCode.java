package sunshine.domain.models;

public class WeatherCode {

    private final Integer code;
    private final String description;

    public WeatherCode(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public Integer getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}


