package ra.demo.parking_management.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ra.demo.parking_management.model.entity.Vehicle;
import ra.demo.parking_management.model.request.VehicleCreateRequest;
import ra.demo.parking_management.model.response.PageResponse;
import ra.demo.parking_management.model.response.VehicleResponse;
import ra.demo.parking_management.repository.VehicleRepository;
import ra.demo.parking_management.service.VehicleService;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public PageResponse<VehicleResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        PageRequest pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));

        Page<Vehicle> vehiclesPage;
        if (keyword == null || keyword.isBlank()) {
            vehiclesPage = vehicleRepository.findAll(pageable);
        } else {
            vehiclesPage = vehicleRepository.findByKeyword(keyword.trim(), (Pageable) pageable);
        }

        return new PageResponse<>(
                vehiclesPage.map(this::toVehicleResponse).getContent(),
                vehiclesPage.getNumber(),
                vehiclesPage.getSize(),
                vehiclesPage.getTotalElements(),
                vehiclesPage.getTotalPages(),
                vehiclesPage.isLast()
        );
    }

    @Override
    public VehicleResponse createVehicle(VehicleCreateRequest request) {
        if (vehicleRepository.findByLicensePlate(request.getLicensePlate()).isPresent()) {
            throw new RuntimeException("Biển số này đã tồn tại");
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setType(request.getType());

        Vehicle saved = vehicleRepository.save(vehicle);
        return toVehicleResponse(saved);
    }

    private VehicleResponse toVehicleResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getLicensePlate(),
                vehicle.getColor(),
                vehicle.getType()
        );
    }
}
