package com.campusnav.campus_navigation.controller;

import com.campusnav.campus_navigation.entity.Location;
import com.campusnav.campus_navigation.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*")
public class LocationController {

    @Autowired
    private LocationRepository locationRepository;

    @GetMapping
    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    @GetMapping("/{id}")
    public Location getLocationById(@PathVariable Long id) {
        return locationRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Location createLocation(@RequestBody Location location) {
        return locationRepository.save(location);
    }

    @PutMapping("/{id}")
    public Location updateLocation(@PathVariable Long id, @RequestBody Location newLocation) {
        return locationRepository.findById(id)
            .map(location -> {
                location.setName(newLocation.getName());
                location.setLatitude(newLocation.getLatitude());
                location.setLongitude(newLocation.getLongitude());
                location.setDescription(newLocation.getDescription());
                location.setPlaceInfo(newLocation.getPlaceInfo()); // ✅ added
                return locationRepository.save(location);
            })
            .orElseGet(() -> {
                newLocation.setId(id);
                return locationRepository.save(newLocation);
            });
    }

    @DeleteMapping("/{id}")
    public void deleteLocation(@PathVariable Long id) {
        locationRepository.deleteById(id);
    }
}
