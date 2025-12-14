package sunshine.domain;

public class City {
    public final String name;
    public final double latitude;
    public final double longitude;

    public City(String name, double latitude, double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}