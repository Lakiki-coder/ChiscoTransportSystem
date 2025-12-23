import lombok.NoArgsConstructor;
import models.Booking;
import models.Bus;
import models.User;
import models.Driver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.BookingRepo;
import repository.UserRepo;
import repository.BusRepo;
import repository.DriverRepo;
import responses.BookingResponse;
import responses.RegisterUserResponse;
import responses.RegisterDriverResponse;
import responses.ViewAvailableBusResponse;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@NoArgsConstructor
public class AdminServiceImpl implements AdminService{
    @Autowired

    DriverRepo driverRepo;
    UserRepo userRepo;
    BusRepo busRepo;
    BookingRepo bookingRepo;
    Booking booking;
    BookRequest bookRequest;

    @Override
    public RegisterDriverResponse registerDriver(RegisterDriver request) {

        Optional<Driver> driver = DriverMapper.map(request);
        if (!driver.isPresent()) throw new  DriverExistException("Driver already exists");
        Driver savedDriver = driverRepo.save(driver.get());
        return DriverMapper.response(savedDriver);
    }

    @Override
    public RegisterUserResponse registerUser(RegisterUser request) {

        Optional<User> user = UserMapper.map(request);
        if (!user.isPresent()) throw new  ClientExistException("Booker already exists");
        User savedUser = userRepo.save(user.get());
        return UserMapper.response(savedUser);
    }

    @Override
    public ViewAvailableBusResponse viewAvailableBus(String id) {
        Optional<Bus> search = busRepo.findById(id);
        if (!search.isPresent()) {
            throw new ClientExistException("Bus with id " + id + " does not exist");
        }

        ViewAvailableBusResponse viewAvailableBus = new ViewAvailableBusResponse();

        String details = search.get().getBusNumber()
                + search.get().getBusType()
                + search.get().getBusCapacity() + " seats - "
                + search.get().getBusCondition();

        viewAvailableBus.setBusDetails(details);



        return viewAvailableBus;
    }

    public BookingResponse bookBus(String id) {

        Optional<User> search = userRepo.findById(id);
        if (!search.isPresent()) {
            throw new ClientExistException("User with id " + id + " does not exist");
        }

        BookingResponse bookingResponse = new BookingResponse();
        bookingResponse.setSeatId(bookRequest.getSeatId());
        bookingResponse.setBookingDate(LocalDateTime.now());
        bookingResponse.setBookingStatus(bookRequest.getBookingStatus());


        //Booking save = bookingRepo.save(search.get());
        return save;

    }

    public Optional validation(String id){
        Optional<Bus> search = busRepo.findById(id);
        if (!search.isPresent()) {
            throw new ClientExistException("Bus with id " + id + " does not exist");
        }
        return search;
    }

}
