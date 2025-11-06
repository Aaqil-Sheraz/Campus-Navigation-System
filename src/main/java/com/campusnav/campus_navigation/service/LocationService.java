package com.campusnav.campus_navigation.service;

import org.springframework.stereotype.Service;

import com.campusnav.campus_navigation.entity.Location;
import com.campusnav.campus_navigation.repository.LocationRepository;

import java.util.List;

@Service
public class LocationService {

    private final LocationRepository repository;

    public LocationService(LocationRepository repository) {
        this.repository = repository;
    }

    public List<Location> getAll() {
        return repository.findAll();
    }

    public Location getByName(String name) {
        return repository.findByName(name);
    }

    public Location save(Location location) {
        return repository.save(location);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
