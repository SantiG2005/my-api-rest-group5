package com.servicio_rest.controller;

import com.servicio_rest.dao.UsuarioDao;
import com.servicio_rest.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioDao  usuarioDao;

    @GetMapping
    public List<Usuario> ListarUsuarios(){
        return usuarioDao.findAll();
    }

    @PostMapping
    public void insertarUsuario(@RequestBody Usuario usuario){
        usuarioDao.save(usuario);
    }

    @PutMapping
    public void modificarUsuario(@RequestBody Usuario usuario){
        usuarioDao.save(usuario);
    }

    @DeleteMapping(value = "/{id}")
    public void eliminarUsuario(@PathVariable("id") Long id){
        usuarioDao.deleteById(id);
    }
}
