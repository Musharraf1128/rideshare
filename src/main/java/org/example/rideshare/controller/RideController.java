package org.example.rideshare.controller;

import jakarta.validation.Valid;
import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.model.Ride;
import org.example.rideshare.service.RideService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping("/rides")
    public ResponseEntity<Ride> createRide(@Valid @RequestBody CreateRideRequest request,
                                           Authentication authentication) {
        String username = authentication.getName();
        Ride ride = rideService.createRide(request, username);
        return new ResponseEntity<>(ride, HttpStatus.CREATED);
    }

    @GetMapping("/user/rides")
    public ResponseEntity<List<Ride>> getUserRides(Authentication authentication) {
        String username = authentication.getName();
        List<Ride> rides = rideService.getUserRides(username);
        return ResponseEntity.ok(rides);
    }

    @GetMapping("/driver/rides/requests")
    public ResponseEntity<List<Ride>> getPendingRides() {
        List<Ride> rides = rideService.getPendingRides();
        return ResponseEntity.ok(rides);
    }

    @PostMapping("/driver/rides/{rideId}/accept")
    public ResponseEntity<Ride> acceptRide(@PathVariable String rideId,
                                          Authentication authentication) {
        String driverUsername = authentication.getName();
        Ride ride = rideService.acceptRide(rideId, driverUsername);
        return ResponseEntity.ok(ride);
    }

    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable String rideId,
                                            Authentication authentication) {
        String username = authentication.getName();
        Ride ride = rideService.completeRide(rideId, username);
        return ResponseEntity.ok(ride);
    }
}
