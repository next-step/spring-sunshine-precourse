package sunshine.api.controller.vo;

import lombok.Getter;
import sunshine.api.controller.enums.CityLocation;

@Getter
public class City {

    private String name;
    private double latitude;
    private double longitude;

    public City(String name) {
        CityLocation cityLocation = CityLocation.from(name);
        this.name = cityLocation.getName();
        this.latitude = cityLocation.getLatitude();
        this.longitude = cityLocation.getLongitude();
    }
}
