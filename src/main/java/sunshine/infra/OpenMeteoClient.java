package sunshine.infra;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import sunshine.controller.Weather;
import sunshine.model.WeatherCode;

/**
 * Open-Meteo API 호출 Infrastructure Layer
 */
@Component
public class OpenMeteoClient {

    private static final String BASE_URL = "https://api.open-meteo.com/v1/forecast";
    private final RestTemplate restTemplate;

    public OpenMeteoClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Open-Meteo API를 호출하여 현재 날씨 정보 조회
     *
     * @param latitude 위도
     * @param longitude 경도
     * @param cityName 도시명
     * @return 날씨 정보
     */
    public Weather getCurrentWeather(double latitude, double longitude, String cityName) {
        String url = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .queryParam("latitude", latitude)
                .queryParam("longitude", longitude)
                .queryParam("current", "temperature_2m,apparent_temperature,relative_humidity_2m,wind_speed_10m,cloud_cover,precipitation,weather_code")
                .queryParam("timezone", "auto")
                .toUriString();

        try {
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            return parseWeatherResponse(response, cityName);
        } catch (Exception e) {
            throw new RuntimeException("날씨 정보를 가져오는데 실패했습니다.", e);
        }
    }

    /**
     * API 응답을 Weather로 변환
     */
    private Weather parseWeatherResponse(JsonNode response, String cityName) {
        JsonNode current = response.get("current");

        double temperature = current.get("temperature_2m").asDouble();
        double apparentTemperature = current.get("apparent_temperature").asDouble();
        double humidity = current.get("relative_humidity_2m").asDouble();
        double windSpeed = current.get("wind_speed_10m").asDouble();
        double cloudCover = current.get("cloud_cover").asDouble();
        double precipitation = current.get("precipitation").asDouble();
        int weatherCode = current.get("weather_code").asInt();
        
        WeatherCode weatherCodeEnum = WeatherCode.fromCode(weatherCode);
        String skyCondition = weatherCodeEnum.getDescription();
        boolean needsUmbrella = weatherCodeEnum.needsUmbrella() || precipitation > 0.1;
        String summary = generateSummary(cityName, temperature, windSpeed, skyCondition, needsUmbrella);

        return new Weather(cityName, temperature, apparentTemperature, skyCondition, humidity, windSpeed, summary, needsUmbrella);
    }



    /**
     * 날씨 요약 문장 생성
     */
    private String generateSummary(String cityName, double temperature, double windSpeed,
                                   String skyCondition, boolean needsUmbrella) {
        String greeting = getGreeting(cityName);
        String tempInfo = getTemperatureInfo(temperature);
        String weatherInfo = getWeatherInfo(skyCondition);
        String windInfo = getWindInfo(windSpeed);
        String advice = getAdvice(needsUmbrella);
        return String.format("%s %s %s %s %s", greeting, tempInfo, weatherInfo, windInfo, advice);
    }

    private String getGreeting(String cityName) {
        return String.format("오늘 %s 날씨를 알려드릴게요.", cityName);
    }

    private String getTemperatureInfo(double temperature) {
        if (temperature >= 25) {
            return String.format("현재 기온은 %.1f도로 따뜻한 날씨입니다.", temperature);
        }
        if (temperature >= 15) {
            return String.format("현재 기온은 %.1f도로 쌌쌌한 날씨입니다.", temperature);
        }
        if (temperature >= 5) {
            return String.format("현재 기온은 %.1f도로 쌌쌌합니다.", temperature);
        }
        return String.format("현재 기온은 %.1f도로 추운 날씨입니다.", temperature);
    }

    private String getWeatherInfo(String skyCondition) {
        return String.format("하늘은 %s이고", skyCondition);
    }

    private String getWindInfo(double windSpeed) {
        if (windSpeed >= 7) {
            return "바람이 강하게 불고 있어요.";
        }
        if (windSpeed >= 3) {
            return "바람이 약하게 불고 있습니다.";
        }
        return "바람이 거의 없어 고요합니다.";
    }

    private String getAdvice(boolean needsUmbrella) {
        if (needsUmbrella) {
            return "외출 시 우산을 챙기시기 바랍니다.";
        }
        return "좋은 하루 보내세요!";
    }
}
