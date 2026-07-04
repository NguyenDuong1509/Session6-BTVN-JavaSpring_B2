package ra.demo.parking_management.service;

import ra.demo.parking_management.model.request.VehicleCreateRequest;
import ra.demo.parking_management.model.response.PageResponse;
import ra.demo.parking_management.model.response.VehicleResponse;

public interface VehicleService {
    PageResponse<VehicleResponse> getPagedVehicles(int page, int size, String sortBy, String direction, String keyword);
    VehicleResponse createVehicle(VehicleCreateRequest request);
}
