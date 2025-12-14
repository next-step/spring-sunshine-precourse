package sunshine.domain.exception;

public class WeatherCodeNotFoundException extends RuntimeException {

    public WeatherCodeNotFoundException(String message) {
        super(message);
    }
}


