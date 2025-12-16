package sunshine.service;

import org.springframework.stereotype.Service;

@Service
public class ClothingRecommendationService {

    public String recommendClothing(double temperature, double apparentTemperature,
                                    String skyCondition, double windSpeed, double humidity, boolean needsUmbrella) {
        String baseRecommendation = getBaseClothingRecommendation(apparentTemperature);
        String weatherAdvice = getWeatherAdvice(skyCondition, windSpeed, humidity, needsUmbrella);
        return "오늘 이런 옷차림을 추천드려요. " + baseRecommendation + weatherAdvice;
    }

    private String getBaseClothingRecommendation(double apparentTemperature) {
        if (apparentTemperature >= 28) {
            return "더운 날씨이니 민소매나 반팔, 반바지 같은 시원한 옷을 입으세요.";
        }
        if (apparentTemperature >= 23) {
            return "따뜻한 날씨이니 반팔이나 얇은 셔츠 정도가 좋겠어요.";
        }
        if (apparentTemperature >= 20) {
            return "쌀쌀한 날씨이니 얇은 가디건이나 긴팔 티셔츠를 추천드려요.";
        }
        if (apparentTemperature >= 17) {
            return "조금 쌀쌀하니 얇은 니트나 맨투맨 정도가 좋겠습니다.";
        }
        if (apparentTemperature >= 12) {
            return "쌀쌀하니 자켓이나 가디건을 챙기세요.";
        }
        if (apparentTemperature >= 9) {
            return "추운 날씨이니 코트나 야상을 입으시기 바랍니다.";
        }
        if (apparentTemperature >= 5) {
            return "매우 추우니 두꺼운 코트와 따뜻한 옷을 챙기세요.";
        }
        return "매우 추운 날씨이니 패딩이나 두꺼운 코트, 목도리와 장갑을 꼭 챙기세요.";
    }

    private String getWeatherAdvice(String skyCondition, double windSpeed, double humidity, boolean needsUmbrella) {
        StringBuilder advice = new StringBuilder();
        addUmbrellaAdvice(advice, needsUmbrella);
        addWindAdvice(advice, windSpeed);
        addHumidityAdvice(advice, humidity);
        return advice.toString();
    }

    private void addUmbrellaAdvice(StringBuilder advice, boolean needsUmbrella) {
        if (needsUmbrella) {
            advice.append(" 비가 올 수 있으니 우산을 꼭 챙기세요.");
        } else {
            advice.append(" 우산은 필요 없을 것 같아요.");
        }
    }

    private void addWindAdvice(StringBuilder advice, double windSpeed) {
        if (windSpeed > 7) {
            advice.append(" 바람이 강하니 바람막이도 추천드려요.");
        }
    }

    private void addHumidityAdvice(StringBuilder advice, double humidity) {
        if (humidity > 80) {
            advice.append(" 습도가 높으니 통풍이 잘 되는 소재의 옷을 선택하세요.");
        }
    }
}