package study;

import java.time.LocalDate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

@Configuration
class Function {
    @Bean
    @Description("Calculate a date after adding days from today")
    public java.util.function.Function<AddDaysRequest, DateResponse> addDaysFromToday() {
        return request -> {
            LocalDate result = LocalDate.now().plusDays(request.days());
            return new DateResponse(result.toString());
        };
    }

    public record AddDaysRequest(int days) {
    }

    public record DateResponse(String date) {
    }


}

