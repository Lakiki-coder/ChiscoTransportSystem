package responses;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookingResponse {

    private String bookingId;
    private String email;
    private String destinationState;
    private String pickupLocation;
    private LocalDate travelDate;
    private LocalDateTime bookingDate = LocalDateTime.now();
    private String userId;
    private String seatId;
    private String bookingStatus;


}
