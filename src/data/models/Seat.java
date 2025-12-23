package models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Seat {

    @Id
    private String seatId;
    private String seatNumber;
    private String seatStatus;
    private String busId;
}
