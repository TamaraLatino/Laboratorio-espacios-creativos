package com.ucr.reco.service;

import com.ucr.reco.model.User;
import com.ucr.reco.repository.UserJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
public class Service {
    @Autowired
    UserJpaRepository repository;

    // Obtiene Usuario
    public List<User> findAll() {
        return repository.findAll();
    }

    // Comprobar que usuario no tenga el mismo codigo
    // y guardar
    public User save(User user) {
        if (user.getName() == null) {
            return null;
        }
        if (user.getEmail() == null) {
            return null;
        }
        if (user.getPassword() == null) {
            return null;
        }
        if (user.getRole() == null) {
            return null;
        }
        if (repository.existsByEmail(user.getEmail())) {
            return null;
        }
        return repository.save(user);
    }

    //Obtiene por id
    public User getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    //
    public boolean existsById(Integer id) {
        return repository.existsById(id);
    }

    public User getByName(String name) {
        return repository.getByName(name);

    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    //  Actualiza usuario
    public User update(Integer id, User user) {
        if (user.getName() == null) {
            return null;
        }
        if (user.getEmail() == null) {
            return null;
        }
        if (user.getPassword() == null) {
            return null;
        }
        if (user.getRole() == null) {
            return null;
        }
        if (!repository.existsById(id)) return null;
        user.setId(id);
        return repository.save(user);
    }


    //Elimina usuario
    public void delete(Integer id) {
        if (!repository.existsById(id)) return;
        repository.deleteById(id);
    }


}
