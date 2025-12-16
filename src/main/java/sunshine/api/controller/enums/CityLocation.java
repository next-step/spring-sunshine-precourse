package sunshine.api.controller.enums;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum CityLocation {

    SEOUL("서울", 37.5665, 126.9784),
    PARIS("파리", 48.8534, 2.3488),
    NEWYORK("뉴욕", 40.7143, -74.006),
    DOKYO("도쿄", 35.4541, 140.2199),
    LONDON("런던", 51.5085, -0.1257);

    private String name;
    private double latitude;
    private double longitude;

    CityLocation(String name, double latitude, double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public static CityLocation from(String cityName) {
        return Arrays.stream(values())
                .filter(e -> e.name.equals(cityName))
                .findFirst().orElseThrow(
                        () -> new IllegalArgumentException("등록되지 않은 도시입니다 : " + cityName)
                );
    }
}
