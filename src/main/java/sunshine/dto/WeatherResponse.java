package sunshine.dto;

public class WeatherResponse {
    private String city;
    private String summary;

    public WeatherResponse(String city, String summary) {
        this.city = city;
        this.summary = summary;
    }

    public String getCity() { return city; }
    public String getSummary() { return summary; }
}
