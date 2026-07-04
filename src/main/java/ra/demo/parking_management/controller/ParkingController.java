package ra.demo.parking_management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.demo.parking_management.model.entity.ParkingTicket;
import ra.demo.parking_management.model.entity.VehicleType;
import ra.demo.parking_management.service.ParkingService;

@Controller
@RequestMapping("/")
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("vehicleTypes", VehicleType.values());
        return "index";
    }

    @PostMapping("/check-in")
    public String checkIn(
            @RequestParam String licensePlate,
            @RequestParam String color,
            @RequestParam VehicleType type,
            Model model) {
        try {
            ParkingTicket ticket = parkingService.checkIn(licensePlate, color, type);
            model.addAttribute("message", "Check-in thành công!");
            model.addAttribute("ticket", ticket);
        } catch (RuntimeException ex) {
            model.addAttribute("error", ex.getMessage());
        }
        model.addAttribute("vehicleTypes", VehicleType.values());
        return "index";
    }

    @PostMapping("/check-out")
    public String checkOut(
            @RequestParam String licensePlate,
            Model model) {
        try {
            ParkingTicket ticket = parkingService.checkOut(licensePlate);
            model.addAttribute("message", "Check-out thành công!");
            model.addAttribute("ticket", ticket);
        } catch (RuntimeException ex) {
            model.addAttribute("error", ex.getMessage());
        }
        model.addAttribute("vehicleTypes", VehicleType.values());
        return "index";
    }
}