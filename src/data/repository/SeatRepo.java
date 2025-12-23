package repository;

import models.Seat;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeatRepo extends MongoRepository<Seat,String> {
}
