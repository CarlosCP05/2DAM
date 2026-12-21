package org.example.examen.domain.usecases.users;

import org.example.examen.data.UserRepository;
import org.example.examen.data.mappers.UsuarioMapper;
import org.example.examen.data.modelo.UserEntity;
import org.example.examen.domain.dto.UserResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServicios {

    private final UserRepository userRepository;
    private final UsuarioMapper mapper;

    public UserServicios(UserRepository userRepository, UsuarioMapper mapper) {
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    public List<UserResponse> listaUsers(){
        return mapper.toDTOList(userRepository.findAll());
    }

    public Object UserId(long id){
        Optional<UserEntity> user = userRepository.findById(id);
        if (user.isEmpty()) return Optional.empty();
        else return mapper.toDTO(user.get());
    }
    
}
