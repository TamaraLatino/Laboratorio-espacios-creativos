package com.ucr.reco.controller;

import com.ucr.reco.model.Space;
import com.ucr.reco.service.SpaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/spaces")
public class SpaceController {

    @Autowired
    SpaceService service;

    @GetMapping()
    public List<Space> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Space getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Space space(@RequestBody Space space) {
        return service.save(space);
    }

    @PutMapping("/{id}")
    public Space update(@PathVariable Integer id, @RequestBody Space space) {
        return service.update(id, space);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);

    }

    @GetMapping("/type/{type}")
    public List<Space> findByTpe(@PathVariable String type) {
        return service.findByType(type);
    }

    @GetMapping("/location/{location}")
    public List<Space> findByLocation(@PathVariable String location) {
        return service.findByLocation(location);
    }
}
