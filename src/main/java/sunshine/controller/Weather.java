package sunshine.controller;

public class Weather {
    private String city;
    private double temperature;
    private double apparentTemperature;
    private String skyCondition;
    private double humidity;
    private double windSpeed;
    private String summary;

    private boolean needsUmbrella;

    public Weather(String city, double temperature, double apparentTemperature, 
                   String skyCondition, double humidity, double windSpeed, String summary, boolean needsUmbrella) {
        this.city = city;
        this.temperature = temperature;
        this.apparentTemperature = apparentTemperature;
        this.skyCondition = skyCondition;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.summary = summary;
        this.needsUmbrella = needsUmbrella;
    }

    public String getCity() { return city; }
    public double getTemperature() { return temperature; }
    public double getApparentTemperature() { return apparentTemperature; }
    public String getSkyCondition() { return skyCondition; }
    public double getHumidity() { return humidity; }
    public double getWindSpeed() { return windSpeed; }
    public String getSummary() { return summary; }
    public boolean isNeedsUmbrella() { return needsUmbrella; }
}
