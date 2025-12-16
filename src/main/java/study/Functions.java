package study;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.time.LocalDate;
import java.util.function.Function;

@Configuration
public class Functions {

    @Description("Calculate a date after adding days from today")
    @Bean
    public Function<AddDayRequest, DateResponse> addDaysFromToday() {
        return request -> {
            var result = LocalDate.now().plusDays(request.days);
            return new DateResponse(result.toString());
        };
    }

    public record AddDayRequest(int days) {

    }

    public record DateResponse(String date) {

    }
}