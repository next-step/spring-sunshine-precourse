package sunshine.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;
import sunshine.controller.Weather;
import sunshine.model.UsageInfo;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class AiSummaryService {
    
    private final ChatClient chatClient;
    private final ConcurrentHashMap<String, String> summaryCache = new ConcurrentHashMap<>();
    private boolean cacheEnabled = true;

    public AiSummaryService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public SummaryResult generateSummary(Weather weather, boolean useCache) {
        String cacheKey = generateCacheKey(weather);
        
        if (useCache && cacheEnabled && summaryCache.containsKey(cacheKey)) {
            return new SummaryResult(summaryCache.get(cacheKey), null);
        }

        try {
            String systemPrompt = "당신은 친근한 날씨 안내 전문가입니다. 주어진 날씨 데이터를 바탕으로 2-3문장의 자연스럽고 친근한 대화체로 날씨를 안내해주세요. '오늘 [location] 날씨를 알려드릴게요' 로 시작하세요.";
            
            String userPrompt = String.format(
                "지역: %s\n기온: %.1f°C\n체감온도: %.1f°C\n날씨: %s\n습도: %.0f%%\n바람: %.1fm/s",
                weather.getCity(), weather.getTemperature(), weather.getApparentTemperature(),
                weather.getSkyCondition(), weather.getHumidity(), weather.getWindSpeed()
            );

            ChatResponse response = chatClient.prompt()
                    .system(systemPrompt)
                    .user(userPrompt)
                    .call()
                    .chatResponse();
            String summary = response.getResult().getOutput().getText();
            
            if (cacheEnabled) {
                summaryCache.put(cacheKey, summary);
            }
            
            return new SummaryResult(summary, response);
        } catch (Exception e) {
            // AI 호출 실패 시 기본 요약 사용
            String fallbackSummary = String.format("오늘 %s 날씨를 알려드릴게요. 현재 기온은 %.1f도이고 날씨는 %s입니다.",
                weather.getCity(), weather.getTemperature(), weather.getSkyCondition());
            return new SummaryResult(fallbackSummary, null);
        }
    }

    public UsageInfo getUsageInfo(Weather weather, boolean fromCache, ChatResponse response) {
        if (fromCache) {
            return new UsageInfo(0, 0, "gemini-2.5-flash-lite", true, 0.0);
        }
        
        if (response == null) {
            int estimatedTokens = estimateTokens(weather);
            return new UsageInfo(estimatedTokens, 50, "gemini-2.5-flash-lite", false, calculateCost(estimatedTokens, 50));
        }
        
        var metadata = response.getMetadata();
        var usage = metadata.getUsage();
        
        if (usage == null) {
            int estimatedTokens = estimateTokens(weather);
            return new UsageInfo(estimatedTokens, 50, "gemini-2.5-flash-lite", false, calculateCost(estimatedTokens, 50));
        }
        
        int inputTokens = usage.getPromptTokens();
        int outputTokens = usage.getTotalTokens() - usage.getPromptTokens();
        double cost = calculateCost(inputTokens, outputTokens);
        
        return new UsageInfo(inputTokens, outputTokens, "gemini-2.5-flash-lite", false, cost);
    }

    private String generateCacheKey(Weather weather) {
        return String.format("%s_%.1f_%.1f_%s_%.0f_%.1f", 
            weather.getCity(), weather.getTemperature(), weather.getApparentTemperature(),
            weather.getSkyCondition(), weather.getHumidity(), weather.getWindSpeed());
    }

    private int estimateTokens(Weather weather) {
        String prompt = String.format("도시: %s, 기온: %.1f°C, 체감온도: %.1f°C, 하늘상태: %s, 습도: %.0f%%, 풍속: %.1fm/s",
            weather.getCity(), weather.getTemperature(), weather.getApparentTemperature(),
            weather.getSkyCondition(), weather.getHumidity(), weather.getWindSpeed());
        return prompt.length() / 4; // 대략적인 토큰 수 계산
    }

    private double calculateCost(int inputTokens, int outputTokens) {
        // Gemini 2.5 Flash Lite 가격 (예시)
        double inputCostPer1K = 0.000075; // $0.000075 per 1K input tokens
        double outputCostPer1K = 0.0003;  // $0.0003 per 1K output tokens
        
        return (inputTokens / 1000.0 * inputCostPer1K) + (outputTokens / 1000.0 * outputCostPer1K);
    }

    public void setCacheEnabled(boolean enabled) {
        this.cacheEnabled = enabled;
    }

    public boolean isCacheEnabled() {
        return cacheEnabled;
    }
    
    public static class SummaryResult {
        private final String summary;
        private final ChatResponse response;
        
        public SummaryResult(String summary, ChatResponse response) {
            this.summary = summary;
            this.response = response;
        }
        
        public String getSummary() { return summary; }
        public ChatResponse getResponse() { return response; }
    }
}