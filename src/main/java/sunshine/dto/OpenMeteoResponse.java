package sunshine.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OpenMeteoResponse {
    @JsonProperty("current")
    private Current currentWeather;

    public Current getCurrentWeather() { return currentWeather; }

    public static class Current {
        @JsonProperty("temperature_2m")
        private double temperature;
        
        @JsonProperty("apparent_temperature")
        private double apparentTemperature;
        
        @JsonProperty("relative_humidity_2m")
        private int humidity;
        
        @JsonProperty("weather_code")
        private int weatherCode;

        public double getTemperature() { return temperature; }
        public void setTemperature(double temperature) { this.temperature = temperature; }
        
        public double getApparentTemperature() { return apparentTemperature; }
        public void setApparentTemperature(double apparentTemperature) { this.apparentTemperature = apparentTemperature; }
        
        public int getHumidity() { return humidity; }
        public void setHumidity(int humidity) { this.humidity = humidity; }
        
        public int getWeatherCode() { return weatherCode; }
        public void setWeatherCode(int weatherCode) { this.weatherCode = weatherCode; }
    }
}