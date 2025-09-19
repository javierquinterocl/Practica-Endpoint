package com.proyecto.demo.service;

import com.proyecto.demo.dto.UserclassRequest;
import com.proyecto.demo.dto.UserclassResponse;
import com.proyecto.demo.model.Userclass;
import com.proyecto.demo.repository.UserclassRepository;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserclassService {
    private final UserclassRepository repository;
    public UserclassService(UserclassRepository repository) {
        this.repository = repository;
    }

    //CREAR UN NUEVO USUARIO
    public UserclassResponse crear(UserclassRequest request){
        Userclass entity = new Userclass();
        entity.setNombre(request.getNombre());
        entity.setEmail(request.getEmail());
        entity.setTelefono(request.getTelefono());

        Userclass guardado = repository.save(entity);
        return new UserclassResponse(guardado.getId(),guardado.getNombre(),guardado.getEmail(),guardado.getTelefono());
    }

    //LISTAR TODOS LOS USUARIOS
    public List<UserclassResponse> listar(){
        return repository.findAll().stream().map(u -> new UserclassResponse(u.getId(),u.getNombre(),u.getEmail(),u.getTelefono())).collect(Collectors.toList());
    }

    //LISTAR POR ID

    public UserclassResponse buscarPorId(Long id){
        Userclass entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado con el id de la entida de "+id));
        return new UserclassResponse(entity.getId(),entity.getNombre(),entity.getEmail(),entity.getTelefono());
    }


    //Actualizar usuario por ID

    public UserclassResponse actualizar(Long id, UserclassRequest request){
        Userclass  entity = repository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado con el id de la entida de "+id));
        entity.setNombre(request.getNombre());
        entity.setEmail(request.getEmail());
        entity.setTelefono(request.getTelefono());

        Userclass actualizado = repository.save(entity);
        return new UserclassResponse(actualizado.getId(),actualizado.getNombre(),actualizado.getEmail(),actualizado.getTelefono());
    }

    //Eliminar Usuario

    public void eliminar(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("El usuario no existe con id " +id);
        }
        repository.deleteById(id);

    }
}
