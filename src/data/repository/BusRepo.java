package repository;

import models.Bus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BusRepo extends MongoRepository<Bus, String> {
}
