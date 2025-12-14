package sunshine.presentations.dto;

public class WeatherResponse {

    private String cityName;
    private Double temperature;
    private Double apparentTemperature;
    private String weatherDescription;
    private Integer humidity;
    private String summary;

    public WeatherResponse() {
    }

    public WeatherResponse(String cityName, Double temperature,
            Double apparentTemperature, String weatherDescription,
            Integer humidity, String summary) {
        this.cityName = cityName;
        this.temperature = temperature;
        this.apparentTemperature = apparentTemperature;
        this.weatherDescription = weatherDescription;
        this.humidity = humidity;
        this.summary = summary;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getApparentTemperature() {
        return apparentTemperature;
    }

    public void setApparentTemperature(Double apparentTemperature) {
        this.apparentTemperature = apparentTemperature;
    }

    public String getWeatherDescription() {
        return weatherDescription;
    }

    public void setWeatherDescription(String weatherDescription) {
        this.weatherDescription = weatherDescription;
    }

    public Integer getHumidity() {
        return humidity;
    }

    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}


