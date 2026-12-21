package org.example.examen.data;

import org.example.examen.data.modelo.CasaEntity;
import org.example.examen.domain.modelo.Casa;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CasaRepository extends ListCrudRepository<CasaEntity, Long> {

    @EntityGraph(attributePaths = {"usuario", "direccion"})
    List<CasaEntity> findByUsuarioId(Long usuarioId);

    @Override
    @EntityGraph(attributePaths = {"usuario", "direccion"})
    List<CasaEntity> findAll();

    @Overridewd
    @EntityGraph(attributePaths = {"usuario", "direccion"})
    Optional<CasaEntity> findById(Long id);

}