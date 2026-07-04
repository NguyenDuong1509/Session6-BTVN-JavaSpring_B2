package ra.demo.parking_management.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ra.demo.parking_management.model.entity.VehicleType;

public class VehicleCreateRequest {
    @NotBlank
    private String licensePlate;

    @NotBlank
    private String color;

    @NotNull
    private VehicleType type;

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }
}
