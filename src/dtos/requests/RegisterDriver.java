import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class RegisterDriver {


    private String FullName;
    private String Email;
    private String PhoneNumber;
    private String alternativeNumber;
}
