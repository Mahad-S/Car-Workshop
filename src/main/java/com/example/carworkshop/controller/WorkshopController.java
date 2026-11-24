package com.example.carworkshop.controller;

import com.example.carworkshop.entity.Customer;
import com.example.carworkshop.entity.Vehicle;
import com.example.carworkshop.repository.CustomerRepository;
import com.example.carworkshop.repository.VehicleRepository;
import com.example.carworkshop.dto.VehicleBrandDTO;
import org.springframework.web.bind.annotation.*;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RestController
public class WorkshopController {

    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    public WorkshopController(CustomerRepository customerRepository,
                              VehicleRepository vehicleRepository) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @PostMapping("/customers")
    public Customer createCustomer(@RequestParam String name,
                                   @RequestParam String phoneNumber) {
        Customer customer = new Customer(name, phoneNumber);
        return customerRepository.save(customer);
    }

    @GetMapping("/customer-id")
    public Long getCustomerId(@RequestParam String name) {
        return customerRepository.findByName(name)
                .map(Customer::getId)
                .orElse(null);
    }

    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return customerRepository.findAllCustomersWithVehicles();
    }

    @PostMapping("/vehicles")
    public Vehicle createVehicle(@RequestParam String registrationNumber,
                                 @RequestParam String brand,
                                 @RequestParam String model,
                                 @RequestParam int productionYear) {
        Vehicle vehicle = new Vehicle(
                registrationNumber, brand, model, productionYear);
        return vehicleRepository.save(vehicle);
    }

    @GetMapping("/vehicles")
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @GetMapping("/vehicles-by-brand")
    public List<Vehicle> getVehiclesByBrand(@RequestParam String brand) {
        return vehicleRepository.findByBrand(brand);
    }

    @PostMapping("/addvehicletocustomer")
    public Vehicle addVehicleToCustomer(@RequestParam Long customerId,
                                        @RequestParam Long vehicleId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        vehicle.setCustomer(customer);

        return vehicleRepository.save(vehicle);
    }

    @PutMapping("/vehicles/{id}/brand")
    @Transactional
    public String updateVehicleBrand(@PathVariable Long id,
                                     @RequestParam String brand) {

        int updated = vehicleRepository.updateVehicleBrand(id, brand);

        if (updated == 0) {
            return "Vehicle not found";
        }

        return "Brand updated";
    }

    @GetMapping("/vehicle-brand-info")
    public List<VehicleBrandDTO> getVehicleBrandInfo() {
        return vehicleRepository.findVehicleBrandInfo()
                .stream()
                .map(v -> new VehicleBrandDTO(
                        v.getRegistrationNumber(),
                        v.getBrand()))
                .toList();
    }
}
