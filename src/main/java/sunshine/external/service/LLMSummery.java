package sunshine.external.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.stereotype.Service;
import sunshine.api.controller.dto.WeatherResDTO;
import sunshine.api.controller.vo.City;
import sunshine.external.dto.OpenMeteoResDTO;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class LLMSummery {

    private final ChatClient client;

    public LLMSummery(ChatClient.Builder builder) {
        this.client = builder.build();
    }

    public WeatherResDTO getWeatherByLLM(City city, OpenMeteoResDTO.OpenMeteoCurrent openMeteoCurrent) {

        var user = new UserMessage("""
                You are a weather assistant.                                                                                  
                Using the information below, generate a single, natural-sounding sentence in Korean that summarizes the current weather in a friendly and informative way.
                """);

        var template = new SystemPromptTemplate("""
                Requirements:
                                        - Mention the region name.
                                        - Include the actual temperature and the feels-like temperature.
                                        - Reflect the weather condition (e.g., sunny, cloudy, rainy).
                                        - Include humidity only if it helps the overall description.
                                        - Keep it concise and suitable for a weather app.
                                        
                                        Weather data:
                                        - Region: {region}
                                        - Temperature: {temperature}°C
                                        - Feels like: {feels_like}°C
                                        - Humidity: {humidity}%
                                        - Condition: {weather_condition}
                """);

        var system = template.createMessage(Map.of("region", city.getName(),
                "temperature", openMeteoCurrent.getTemperature_2m(),
                "feels_like", openMeteoCurrent.getApparent_temperature(),
                "humidity", openMeteoCurrent.getRelative_humidity_2m(),
                "weather_condition", openMeteoCurrent.getWeather_code()));
        var prompt = new Prompt(List.of(user, system));

        WeatherResDTO weatherResDTO = new WeatherResDTO();
        ChatResponse chatResponse = client.prompt(prompt)
                .call()
                .chatResponse();

        weatherResDTO.setReportContent(chatResponse.getResult().getOutput().getText());
        log(chatResponse);
        return weatherResDTO;
    }

    private void log(ChatResponse response) {
        ChatResponseMetadata metadata = response.getMetadata();
        Usage usage = metadata.getUsage();

        int promptTokens = usage.getPromptTokens();
        int completionTokens = usage.getCompletionTokens();
        int totalTokens = usage.getTotalTokens();

        String model = metadata.getModel();

        log.info(
                "[LLM_USAGE] model={}, promptTokens={}, completionTokens={}, totalTokens={}",
                model,
                promptTokens,
                completionTokens,
                totalTokens
        );
    }
}
