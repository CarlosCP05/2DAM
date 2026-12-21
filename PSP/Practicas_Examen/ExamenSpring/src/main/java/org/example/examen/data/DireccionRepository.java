package org.example.examen.data;

import org.example.examen.data.modelo.DireccionEntity;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DireccionRepository extends ListCrudRepository<DireccionEntity, Long> {

    boolean existsByCalleIgnoreCaseAndNumeroIgnoreCaseAndCiudadIgnoreCaseAndProvinciaIgnoreCaseAndCodigoPostalIgnoreCaseAndPaisIgnoreCase(
            String calle,
            String numero,
            String ciudad,
            String provincia,
            String codigoPostal,
            String pais
    );
}
