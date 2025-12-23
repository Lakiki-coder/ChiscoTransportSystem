import responses.RegisterUserResponse;
import responses.RegisterDriverResponse;
import responses.ViewAvailableBusResponse;

public interface AdminService {

    RegisterDriverResponse registerDriver(RegisterDriver request);
    RegisterUserResponse registerUser(RegisterUser request);
    ViewAvailableBusResponse viewAvailableBus(String id);
}
