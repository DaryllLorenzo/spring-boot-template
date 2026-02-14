package com.example.connectionpostgres.Repositories;

import com.example.connectionpostgres.Entities.Dog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/*
save(Dog dog)	Guarda o actualiza un perro
findById(Long id)	Busca un perro por su ID
findAll()	Obtiene todos los perros
deleteById(Long id)	Elimina un perro por ID
delete(Dog dog)	Elimina un perro
count()	Cuenta cuántos perros hay
existsById(Long id)	Verifica si existe un perro
 */

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
    // additional methods if are needed
}
