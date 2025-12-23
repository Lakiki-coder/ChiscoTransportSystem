package models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class Booking {

    @Id
    private String bookingId;
    private LocalDateTime bookingDate = LocalDateTime.now();
    private String userId;
    private String seatId;
    private String bookingStatus;
}
