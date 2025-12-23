package responses;

import lombok.Data;


@Data
public class RegisterDriverResponse {

    private String driverId;
    private String FullName;
    private String Email;
    private String PhoneNumber;
    private String alternativeNumber;
}
