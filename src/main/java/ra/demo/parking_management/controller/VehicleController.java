package ra.demo.parking_management.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import ra.demo.parking_management.model.request.VehicleCreateRequest;
import ra.demo.parking_management.model.response.ApiResponse;
import ra.demo.parking_management.model.response.PageResponse;
import ra.demo.parking_management.model.response.VehicleResponse;
import ra.demo.parking_management.service.VehicleService;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping
    public ApiResponse<PageResponse<VehicleResponse>> getVehicles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction,
            @RequestParam(required = false) String keyword
    ) {
        PageResponse<VehicleResponse> response = vehicleService.getPagedVehicles(page, size, sortBy, direction, keyword);
        return new ApiResponse<>(true, "OK", response);
    }

    @PostMapping
    public ApiResponse<VehicleResponse> createVehicle(@Valid @RequestBody VehicleCreateRequest request) {
        VehicleResponse response = vehicleService.createVehicle(request);
        return new ApiResponse<>(true, "Vehicle created", response);
    }
}
