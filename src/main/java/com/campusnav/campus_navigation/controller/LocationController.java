package com.campusnav.campus_navigation.controller;

import com.campusnav.campus_navigation.entity.Location;
import com.campusnav.campus_navigation.repository.LocationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/locations")
public class LocationController {

    private final LocationRepository locationRepository;

    public LocationController(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @GetMapping
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    @PostMapping
    public Location addLocation(@RequestBody Location location) {
        return locationRepository.save(location);
    }

    // ✅ Update an existing location
    @PutMapping("/{id}")
    public Location updateLocation(@PathVariable Long id, @RequestBody Location updatedLocation) {
        return locationRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedLocation.getName());
                    existing.setLatitude(updatedLocation.getLatitude());
                    existing.setLongitude(updatedLocation.getLongitude());
                    existing.setDescription(updatedLocation.getDescription());
                    return locationRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Location not found with id " + id));
    }

    // ✅ Delete a location
    @DeleteMapping("/{id}")
    public String deleteLocation(@PathVariable Long id) {
        if (!locationRepository.existsById(id)) {
            throw new RuntimeException("Location not found with id " + id);
        }
        locationRepository.deleteById(id);
        return "Location deleted successfully";
    }
}
