import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import responses.RegisterDriverResponse;

@RestController
@RequestMapping
public class DriverController {

    @Autowired
    AdminService  adminService;

    @PostMapping("/register")
    public RegisterDriverResponse registers(@RequestBody RegisterDriver request) {

        return adminService.registerDriver(request);
    }
}
