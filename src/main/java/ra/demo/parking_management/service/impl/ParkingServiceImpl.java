package ra.demo.parking_management.service.impl;

import org.springframework.stereotype.Service;
import ra.demo.parking_management.model.entity.ParkingTicket;
import ra.demo.parking_management.model.entity.Vehicle;
import ra.demo.parking_management.model.entity.VehicleType;
import ra.demo.parking_management.model.entity.Zone;
import ra.demo.parking_management.repository.ParkingTicketRepository;
import ra.demo.parking_management.repository.VehicleRepository;
import ra.demo.parking_management.repository.ZoneRepository;
import ra.demo.parking_management.service.ParkingService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingServiceImpl implements ParkingService {
    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;
    private final ParkingTicketRepository ticketRepository;

    public ParkingServiceImpl(VehicleRepository vehicleRepository, ZoneRepository zoneRepository, ParkingTicketRepository ticketRepository) {
        this.vehicleRepository = vehicleRepository;
        this.zoneRepository = zoneRepository;
        this.ticketRepository = ticketRepository;
    }

    @Override
    public ParkingTicket checkIn(String licensePlate, String color, VehicleType type) {
        Vehicle vehicle = vehicleRepository.findByLicensePlate(licensePlate)
                .orElseGet(() -> {
                    Vehicle newVehicle = new Vehicle();
                    newVehicle.setLicensePlate(licensePlate);
                    newVehicle.setColor(color);
                    newVehicle.setType(type);
                    return vehicleRepository.save(newVehicle);
                });
        boolean isAlreadyIn = ticketRepository.findByVehicleIdAndCheckOutTimeIsNull(vehicle.getId()).isPresent();
        if (isAlreadyIn) {
            throw new RuntimeException("Xe này hiện đang ở trong bãi rồi!");
        }
        List<Zone> zones = zoneRepository.findAll();
        Zone availableZone = zones.stream()
                .filter(z -> z.getOccupiedSpots() < z.getCapacity())
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Bãi đỗ xe đã đầy, không còn khu vực nào trống!"));
        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);
        ticket.setZone(availableZone);
        ticket.setCheckInTime(LocalDateTime.now());

        availableZone.setOccupiedSpots(availableZone.getOccupiedSpots() + 1);
        zoneRepository.save(availableZone);

        return ticketRepository.save(ticket);
    }

    @Override
    public ParkingTicket checkOut(String licensePlate) {
        Vehicle vehicle = vehicleRepository.findByLicensePlate(licensePlate)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy xe với biển số này!"));
        ParkingTicket ticket = ticketRepository.findByVehicleIdAndCheckOutTimeIsNull(vehicle.getId())
                .orElseThrow(() -> new RuntimeException("Xe này không ở trong bãi hoặc đã check-out rồi!"));
        ticket.setCheckOutTime(LocalDateTime.now());
        Zone zone = ticket.getZone();
        zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);
        zoneRepository.save(zone);

        return ticketRepository.save(ticket);
    }
}
