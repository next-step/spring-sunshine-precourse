package sunshine.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ClothesRecommendService {

    @Value("${spring.ai.google.genai.api-key}")
    private String apiKey;

    public String getClothesRecommend(String summary){
        Client client = Client.builder()
                .apiKey(apiKey)
                .build();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        summary + "\n\n\n 위의 내용은 오늘 날씨에 대한 요약입니다. 이 날씨에 맞는 복장을 추천해주세요.",

                        null
                );
        return response.text();
    }
}
