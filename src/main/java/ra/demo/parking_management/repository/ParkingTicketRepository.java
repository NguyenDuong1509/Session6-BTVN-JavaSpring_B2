package ra.demo.parking_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.demo.parking_management.model.entity.ParkingTicket;

import java.util.Optional;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket,Long> {
    Optional<ParkingTicket> findByVehicleIdAndCheckOutTimeIsNull(Long vehicleId);
}
