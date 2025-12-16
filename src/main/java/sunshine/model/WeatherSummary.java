package sunshine.model;

public class WeatherSummary {
    private String city;
    private double temperature;
    private double apparentTemperature;
    private String skyCondition;
    private double humidity;
    private double windSpeed;
    private String aiSummary;
    private String clothingRecommendation;
    private boolean fromCache;
    private UsageInfo usageInfo;

    private boolean needsUmbrella;

    public WeatherSummary(String city, double temperature, double apparentTemperature, 
                         String skyCondition, double humidity, double windSpeed, 
                         String aiSummary, String clothingRecommendation, boolean needsUmbrella, boolean fromCache, UsageInfo usageInfo) {
        this.city = city;
        this.temperature = temperature;
        this.apparentTemperature = apparentTemperature;
        this.skyCondition = skyCondition;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.aiSummary = aiSummary;
        this.clothingRecommendation = clothingRecommendation;
        this.needsUmbrella = needsUmbrella;
        this.fromCache = fromCache;
        this.usageInfo = usageInfo;
    }

    // Getters
    public String getCity() { return city; }
    public double getTemperature() { return temperature; }
    public double getApparentTemperature() { return apparentTemperature; }
    public String getSkyCondition() { return skyCondition; }
    public double getHumidity() { return humidity; }
    public double getWindSpeed() { return windSpeed; }
    public String getAiSummary() { return aiSummary; }
    public String getClothingRecommendation() { return clothingRecommendation; }
    public boolean isFromCache() { return fromCache; }
    public boolean isNeedsUmbrella() { return needsUmbrella; }
    public UsageInfo getUsageInfo() { return usageInfo; }
}