package ra.demo.parking_management.model.response;

import ra.demo.parking_management.model.entity.VehicleType;

public class VehicleResponse {
    private Long id;
    private String licensePlate;
    private String color;
    private VehicleType type;

    public VehicleResponse() {
    }

    public VehicleResponse(Long id, String licensePlate, String color, VehicleType type) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.color = color;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
