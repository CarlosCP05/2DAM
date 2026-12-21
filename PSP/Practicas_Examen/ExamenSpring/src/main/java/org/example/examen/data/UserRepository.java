package org.example.examen.data;


import org.example.examen.data.modelo.UserEntity;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends ListCrudRepository<UserEntity, Long> {

    Optional<UserEntity> findByName(String name);

    Optional<UserEntity> findByCodigoActivacion(String codigo);

    void deleteById(long id);

    boolean existsByName(String name);
}
