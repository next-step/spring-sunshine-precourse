package sunshine.domain;

public class WeatherInfo {
    public final double temperature;
    public final double apparentTemperature;
    public final int humidity;
    public final String description;

    public WeatherInfo(double temperature, double apparentTemperature, int humidity, int weatherCode) {
        this.temperature = temperature;
        this.apparentTemperature = apparentTemperature;
        this.humidity = humidity;
        this.description = getWeatherDescription(weatherCode);
    }

    public String generateSummary(String cityName) {
        return String.format("현재 %s의 기온은 %.1f°C(체감 %.1f°C)입니다. 날씨는 %s이며, 습도는 %d%%입니다.", 
                           cityName, temperature, apparentTemperature, description, humidity);
    }

    private String getWeatherDescription(int weatherCode) {
        if (weatherCode == 0) 
            return "맑음";
        if (isCloudyWeather(weatherCode)) 
            return "구름";
        if (isFoggyWeather(weatherCode)) 
            return "안개";
        if (isDrizzleWeather(weatherCode)) 
            return "이슬비";
        if (isRainyWeather(weatherCode)) 
            return "비";
        if (isSnowyWeather(weatherCode)) 
            return "눈";
        if (isShowerWeather(weatherCode)) 
            return "소나기";
        if (isThunderstormWeather(weatherCode)) 
            return "뇌우";
        return "흐림";
    }

    private boolean isCloudyWeather(int weatherCode) {
        return weatherCode == 1 || weatherCode == 2 || weatherCode == 3;
    }

    private boolean isFoggyWeather(int weatherCode) {
        return weatherCode == 45 || weatherCode == 48;
    }

    private boolean isDrizzleWeather(int weatherCode) {
        return weatherCode == 51 || weatherCode == 53 || weatherCode == 55;
    }

    private boolean isRainyWeather(int weatherCode) {
        return weatherCode == 61 || weatherCode == 63 || weatherCode == 65;
    }

    private boolean isSnowyWeather(int weatherCode) {
        return weatherCode == 71 || weatherCode == 73 || weatherCode == 75;
    }

    private boolean isShowerWeather(int weatherCode) {
        return weatherCode == 80 || weatherCode == 81 || weatherCode == 82;
    }

    private boolean isThunderstormWeather(int weatherCode) {
        return weatherCode == 95 || weatherCode == 96 || weatherCode == 99;
    }
}