package sunshine.model;

import java.util.Arrays;

public enum WeatherCode {
    CLEAR("맑음", 0),
    PARTLY_CLOUDY("구름 조금", 1, 2),
    CLOUDY("흐림", 3),
    FOG("안개", 45, 48),
    DRIZZLE("이슬비", 51, 53, 55),
    FREEZING_DRIZZLE("어는 이슬비", 56, 57),
    RAIN("비", 61, 63, 65),
    FREEZING_RAIN("어는 비", 66, 67),
    SNOW("눈", 71, 73, 75),
    SNOW_GRAINS("싸락눈", 77),
    RAIN_SHOWER("소나기", 80, 81, 82),
    SNOW_SHOWER("눈 소나기", 85, 86),
    THUNDERSTORM("뇌우", 95),
    THUNDERSTORM_WITH_HAIL("우박을 동반한 뇌우", 96, 99),
    UNKNOWN("알 수 없음");

    private final String description;
    private final int[] codes;

    WeatherCode(String description, int... codes) {
        this.description = description;
        this.codes = codes;
    }

    public String getDescription() {
        return description;
    }

    public boolean needsUmbrella() {
        return this == DRIZZLE || this == FREEZING_DRIZZLE || this == RAIN || 
               this == FREEZING_RAIN || this == RAIN_SHOWER || this == THUNDERSTORM || 
               this == THUNDERSTORM_WITH_HAIL;
    }

    public static WeatherCode fromCode(int code) {
        return Arrays.stream(values())
                .filter(wc -> Arrays.stream(wc.codes).anyMatch(c -> c == code))
                .findFirst()
                .orElse(UNKNOWN);
    }
}