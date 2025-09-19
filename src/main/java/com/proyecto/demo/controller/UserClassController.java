package com.proyecto.demo.controller;
import org.springframework.web.bind.annotation.*;
import com.proyecto.demo.dto.UserclassRequest;
import com.proyecto.demo.dto.UserclassResponse;
import com.proyecto.demo.service.UserclassService;

import java.util.List;

@RestController
@RequestMapping("/userclass")
public class UserClassController {

    private final UserclassService service;

    public UserClassController(UserclassService service){

        this.service = service;
    }

    @PostMapping
    public UserclassResponse crear(@RequestBody UserclassRequest request){
        return service.crear(request);
    }
    //http: //localhost:8080/userclass

    @GetMapping
    public List<UserclassResponse> listar(){
        return service.listar();
    }
    //http: //localhost:8080/userclass/id

    @GetMapping("/{id}")
    public UserclassResponse buscarPorId(@PathVariable Long id){
        return service.buscarPorId(id);
    }
    //http: //localhost:8080/userclass/id

    @PutMapping("/{id}")
    public UserclassResponse actualizar(@PathVariable Long id, @RequestBody UserclassRequest request){
        return service.actualizar(id, request);
    }
    //http: //localhost:8080/userclass/id

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }

}
