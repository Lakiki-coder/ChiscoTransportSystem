import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import responses.RegisterUserResponse;


@RestController
@RequestMapping("/client")
public class BookerController {

    @Autowired
    AdminService  adminService;

        @PostMapping("/register")
        public RegisterUserResponse registers(@RequestBody RegisterUser request) {

            return adminService.registerUser(request);
        }
}
