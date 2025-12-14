package sunshine.service;

import org.springframework.stereotype.Service;
import sunshine.domain.City;

import java.util.HashMap;
import java.util.Map;

@Service
public class CityService {
    private final Map<String, City> cities = new HashMap<>();

    public CityService() {
        cities.put("Seoul", new City("Seoul", 37.5665, 126.9780));
        cities.put("Tokyo", new City("Tokyo", 35.6762, 139.6503));
        cities.put("NewYork", new City("NewYork", 40.7128, -74.0060));
        cities.put("Paris", new City("Paris", 48.8566, 2.3522));
        cities.put("London", new City("London", 51.5074, -0.1278));
    }

    public City findByName(String cityName) {
        City city = cities.get(cityName);
        if (city == null) {
            throw new IllegalArgumentException("지원하지 않는 도시입니다: " + cityName);
        }
        return city;
    }
}