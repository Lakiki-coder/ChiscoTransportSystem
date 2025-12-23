package models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Bus {

    @Id
    private String busNumber;
    private String busCondition;
    private String busCapacity;
    private String busType;
    private String condition;

}
