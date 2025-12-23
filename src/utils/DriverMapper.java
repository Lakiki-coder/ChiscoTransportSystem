import models.Driver;
import responses.RegisterDriverResponse;

import java.util.Optional;

public class DriverMapper {


    public static Optional<Driver> map(RegisterDriver request) {

        Driver driver = new Driver();

        driver.setFullName(request.getFullName());
        driver.setEmail(request.getEmail());
        driver.setPhoneNumber(request.getPhoneNumber());
        driver.setAlternativeNumber(request.getAlternativeNumber());

        return Optional.of(driver);
    }


    public static RegisterDriverResponse response(Driver driver){

        RegisterDriverResponse response = new RegisterDriverResponse();

        response.setFullName(driver.getFullName());
        response.setEmail(driver.getEmail());
        response.setDriverId(driver.getDriverId());
        response.setPhoneNumber(driver.getPhoneNumber());
        response.setAlternativeNumber(driver.getAlternativeNumber());

        return response;
    }
}

