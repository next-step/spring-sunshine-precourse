package study;

import java.util.Map;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JokeController {
    private final ChatClient client;

    public JokeController(ChatClient.Builder builder) {
        this.client = builder.build();
    }

    @GetMapping("/joke")
    public String joke(
            @RequestParam(defaultValue = "Tell me a joke") String message,
            @RequestParam(defaultValue = "Programming") String topic) {
        var template = new PromptTemplate("Tell me a joke about {topic}");
        var prompt = template.render(Map.of("topic", topic));
        return client.prompt(prompt)
                .call()
                .content();
    }


    @GetMapping("/joke2")
    public ChatResponse joke2(
            @RequestParam(defaultValue = "Bob") String name,
            @RequestParam(defaultValue = "pirate") String voice) {


        var template = new PromptTemplate("Tell me a joke about {topic}");

        var userMessage = new UserMessage("""
                Tell me about three famous pirates from the Golden Age of Piracy and what they did.
                Write at least one sentence for each pirate.
                """
        );
        var systemPromptTemplate = new SystemPromptTemplate("""
                You are a helpful AI assistant.
                You are an AI assistant that helps people find information.
                Your name is {name}.
                You should reply to the user's request using your name and in the style of a {voice}.
                """
        );

        var systemMessage =
                systemPromptTemplate.createMessage(Map.of("name", name, "voice", voice));
        var prompt = new Prompt(userMessage, systemMessage);
        client.prompt(prompt).call().chatResponse();

        return client.prompt(prompt)
                .call()
                .chatResponse();
    }



//
//    @GetMapping("/actors")
//    public ActorFilms actors(
//            @RequestParam(defaultValue = "Bob") String actor
//    ) {
//
//        var beanOutputConverter = new BeanOutputConverter<>(ActorFilms.class);
//        var format = beanOutputConverter.getFormat();
//        var userMessage = """
//            Generate the filmography of 5 movies for {actor}.
//            {format}
//            """;
//        var promptTemplate = new PromptTemplate(Map.of("actor", actor, "format", format));
//        var prompt = promptTemplate.create();
//        beanOutputConverter.convert(chatClient.prompt(prompt).call().chatResponse().getResult().getOutput().getText());
//
//
//        return
//
//    }
//
//    public Vase
}
