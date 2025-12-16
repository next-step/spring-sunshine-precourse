package sunshine.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ClothingRecommendationServiceTest {

    private ClothingRecommendationService clothingRecommendationService;

    @BeforeEach
    void setUp() {
        clothingRecommendationService = new ClothingRecommendationService();
    }

    @Test
    @DisplayName("매우 더운 날씨(28도 이상)에 대한 복장 추천")
    void recommendClothingForVeryHotWeather() {
        String recommendation = clothingRecommendationService.recommendClothing(
                30.0, 32.0, "맑음", 2.0, 60.0);

        assertThat(recommendation).contains("오늘 이런 옷차림을 추천드려요");
        assertThat(recommendation).contains("더운 날씨이니 민소매나 반팔");
    }

    @Test
    @DisplayName("따뜻한 날씨(23-27도)에 대한 복장 추천")
    void recommendClothingForWarmWeather() {
        String recommendation = clothingRecommendationService.recommendClothing(
                25.0, 25.0, "맑음", 3.0, 50.0);

        assertThat(recommendation).contains("따뜻한 날씨이니 반팔이나 얇은 셔츠");
    }

    @Test
    @DisplayName("쌀쌀한 날씨(20-22도)에 대한 복장 추천")
    void recommendClothingForCoolWeather() {
        String recommendation = clothingRecommendationService.recommendClothing(
                21.0, 21.0, "맑음", 4.0, 55.0);

        assertThat(recommendation).contains("쌀쌀한 날씨이니 얇은 가디건이나 긴팔 티셔츠");
    }

    @Test
    @DisplayName("매우 추운 날씨(5도 미만)에 대한 복장 추천")
    void recommendClothingForVeryColdWeather() {
        String recommendation = clothingRecommendationService.recommendClothing(
                2.0, 0.0, "맑음", 5.0, 40.0);

        assertThat(recommendation).contains("매우 추운 날씨이니 패딩이나 두꺼운 코트");
    }

    @Test
    @DisplayName("비 오는 날씨에 우산 추천")
    void recommendUmbrellaForRainyWeather() {
        String recommendation = clothingRecommendationService.recommendClothing(
                15.0, 15.0, "비", 3.0, 80.0);

        assertThat(recommendation).contains("비가 올 수 있으니 우산을 꼭 챙기세요");
    }

    @Test
    @DisplayName("강한 바람에 바람막이 추천")
    void recommendWindbreakerForWindyWeather() {
        String recommendation = clothingRecommendationService.recommendClothing(
                18.0, 18.0, "맑음", 8.0, 60.0);

        assertThat(recommendation).contains("바람이 강하니 바람막이도 추천드려요");
    }

    @Test
    @DisplayName("높은 습도에 통풍 소재 추천")
    void recommendBreathableFabricForHighHumidity() {
        String recommendation = clothingRecommendationService.recommendClothing(
                22.0, 22.0, "맑음", 2.0, 85.0);

        assertThat(recommendation).contains("습도가 높으니 통풍이 잘 되는 소재");
    }
}