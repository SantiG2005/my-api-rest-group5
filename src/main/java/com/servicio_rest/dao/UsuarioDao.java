package com.servicio_rest.dao;

import com.servicio_rest.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UsuarioDao extends JpaRepository<Usuario, Long> {

}
