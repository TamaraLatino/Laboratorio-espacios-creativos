package com.ucr.reco.service;

import com.ucr.reco.model.Space;
import com.ucr.reco.repository.SpaceRepository;
import com.ucr.reco.repository.UserJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpaceService {
    @Autowired
    SpaceRepository repository;

    //Obtiene espacio findAll
    public List<Space> findAll() {
        return repository.findAll();
    }

    //Obtiene por id getById
    public Space getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    //Crea espacio save
    public Space save(Space space) {
        return repository.save(space);
    }

    //Actualiza espacio update
    public Space update(Integer id, Space space) {
        if (space.getName() == null) {
            return null;
        }
        if (space.getLocation() == null) {
            return null;
        }
        if (space.getType() == null) {
            return null;
        }
        if (!repository.existsById(id)) return null;
        space.setId(id);
        return repository.save(space);
    }

    //Elimina espacio delete
    public void delete(Integer id) {
        if (!repository.existsById(id)) return;
        repository.deleteById(id);
    }

    //Por tipo findByType
    public List<Space> findByType(String type) {
        return repository.findByType(type);
    }

    //Por ubicación findByLocation
    public List<Space> findByLocation(String location) {
        return repository.findByLocation(location);
    }
}
