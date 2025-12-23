import lombok.Data;
import models.Gender;

@Data
public class RegisterUser {



        private String fullname;
        private String email;
        private String phone;
        private String alternativeNumber;
        private Gender gender;



}
