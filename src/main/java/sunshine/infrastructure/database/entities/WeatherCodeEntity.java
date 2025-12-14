package sunshine.infrastructure.database.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "weather_codes")
public class WeatherCodeEntity {

    @Id
    @Column(nullable = false)
    private Integer code;

    @Column(nullable = false)
    private String description;

    public WeatherCodeEntity() {
    }

    public WeatherCodeEntity(Integer code, String description) {
        this.code = code;
        this.description = description;
    }

    public Integer getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}


