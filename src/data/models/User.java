package models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class User {

    private String fullname;
    @Id
    private String email;
    private String phone;
    private String address;
    private String city;
    private Gender gender;
    private String destinationState;
    private String alternativeNumber;
    private String bookSeat;

}
