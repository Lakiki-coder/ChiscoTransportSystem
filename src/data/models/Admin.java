package models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Document
public class Admin {

    private String fullName;
    @Id
    private String email;
    private List<User> users =  new ArrayList<>();
    private List<Driver> drivers = new ArrayList<>();
    private List<Bus> buses = new ArrayList<>();
    private String address;
    private String phone;
    private List<Ticket> tickets = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private List<Seat>seats = new ArrayList<>();

}
