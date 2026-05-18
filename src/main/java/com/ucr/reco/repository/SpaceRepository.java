package com.ucr.reco.repository;

import com.ucr.reco.model.Space;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpaceRepository extends JpaRepository<Space, Integer> {
//    Buscar por type
//    Buscar por location

    // Retorna todos los espacios disponibles
    List<Space> findAll();//List se usa cuando se esperan varios resultados

    // Retorna todos los espacios que coincidan con el tipo
    List <Space> findByType(String type);

    // Retorna todos los espacios que coincidan con la ubicación
    List <Space> findByLocation(String location);

    // Guarda un nuevo espacio en la base de datos
    Space save(Space space);// este se ua cuando solo se espera un resultado

    // Busca y retorna un espacio por su id
    Space getById(Integer id);

    // Verifica si existe un espacio con ese id
    boolean existsById(Integer id);

}
