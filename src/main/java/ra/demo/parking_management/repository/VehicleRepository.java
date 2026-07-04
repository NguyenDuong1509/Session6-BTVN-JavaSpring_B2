package ra.demo.parking_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.parking_management.model.entity.Vehicle;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle , Long> {
    Optional<Vehicle> findByLicensePlate(String licensePlate);
}
