package sunshine.domain.models;

public class Weather {

    private final Double temperature;
    private final Double apparentTemperature;
    private final Integer weatherCode;
    private final Integer humidity;
    private final Double windSpeed;

    public Weather(Double temperature, Double apparentTemperature,
            Integer weatherCode, Integer humidity, Double windSpeed) {
        this.temperature = temperature;
        this.apparentTemperature = apparentTemperature;
        this.weatherCode = weatherCode;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }

    public Double getTemperature() {
        return temperature;
    }

    public Double getApparentTemperature() {
        return apparentTemperature;
    }

    public Integer getWeatherCode() {
        return weatherCode;
    }

    public Integer getHumidity() {
        return humidity;
    }

    public Double getWindSpeed() {
        return windSpeed;
    }
}


