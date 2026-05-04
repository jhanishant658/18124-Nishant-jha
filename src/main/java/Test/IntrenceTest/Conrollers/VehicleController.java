package Test.IntrenceTest.Conrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import Test.IntrenceTest.Dtos.Vehicle;
import Test.IntrenceTest.Services.DepotService;
import Test.IntrenceTest.Services.KnapsackService;

@RestController
public class VehicleController {

    @Autowired
    private DepotService depotService;

    @GetMapping("/optimize")
    public int optimize() {

        List<Vehicle> vehicles = depotService.fetchVehicles();

        int maxHours = 8; // example

        return KnapsackService. solveOptimized(vehicles, maxHours);
    }
}
