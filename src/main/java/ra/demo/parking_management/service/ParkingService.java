package ra.demo.parking_management.service;

import org.springframework.stereotype.Service;
import ra.demo.parking_management.model.entity.ParkingTicket;
import ra.demo.parking_management.model.entity.VehicleType;

@Service
public interface ParkingService {
    ParkingTicket checkIn(String licensePlate, String color, VehicleType type);
    ParkingTicket checkOut(String licensePlate);

}
