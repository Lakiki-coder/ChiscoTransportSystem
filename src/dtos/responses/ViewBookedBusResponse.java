package responses;

import lombok.Data;
import models.Bus;
import org.springframework.data.annotation.Id;

import java.util.ArrayList;
import java.util.List;

@Data
public class ViewBookedBusResponse {

    private List<Bus> buses = new ArrayList<Bus>();

}
