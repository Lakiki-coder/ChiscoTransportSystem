package models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Driver {

    @Id
    private String driverId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String alternativeNumber;
}
