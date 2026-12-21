package org.example.examen.domain.usecases.casas;

import jakarta.servlet.http.HttpSession;
import org.example.examen.data.CasaRepository;
import org.example.examen.data.mappers.CasaMapper;
import org.example.examen.data.modelo.CasaEntity;
import org.example.examen.domain.dto.CasaResponse;
import org.example.examen.domain.modelo.Casa;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CasaServicios {

    private final CasaRepository casaRepository;
    private final CasaMapper mapper;

    public CasaServicios(CasaRepository casaRepository, CasaMapper mapper) {
        this.casaRepository = casaRepository;
        this.mapper = mapper;
    }

    public List<Casa> listaCasas(){
        return mapper.toModelList(casaRepository.findAll());
    }

    public Object CasaId(long id){
        Optional<CasaEntity> casa = casaRepository.findById(id);
        if (casa.isEmpty()) return Optional.empty();
        else return mapper.toModel(casa.get());
    }

    public Object CasaIdAddress(long id){
        Optional<CasaEntity> casa = casaRepository.findById(id);
        if (casa.isEmpty()) return Optional.empty();
        else return mapper.toModel(casa.get()).direccion();
    }

    public List<Casa> listaCasasId(long id){
        return mapper.toModelList(casaRepository.findByUsuarioId(id));
    }


//    public Casa newCasa(Casa casa) {
//        return casaRepository.save(casa);
//    }
}
