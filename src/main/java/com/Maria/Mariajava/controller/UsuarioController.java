package com.Maria.Mariajava.controller;

import com.Maria.Mariajava.business.UsuarioService;
import com.Maria.Mariajava.infrasctruture.entitys.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service){
        this.service= service;
    }
    @PostMapping
    public Usuario criar(@RequestBody Usuario usuario){
        return service.salva(usuario);
    }

    @GetMapping
    public List<Usuario>listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public Usuario BuscarPorId(@PathVariable String id){
        return service.buscarId(id);
    }
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable String id){
        service.deletar(id);
    }

}
