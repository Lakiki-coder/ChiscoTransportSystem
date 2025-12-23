package models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class Ticket {

    @Id
    private String ticketId;
    private String ticketNumber;
    private String bookingId;
    private LocalDateTime issueDateAndTime = LocalDateTime.now();

}
