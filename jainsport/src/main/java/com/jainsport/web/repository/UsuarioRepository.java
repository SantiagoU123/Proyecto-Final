package com.jainsport.web.repository;

import com.jainsport.web.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Buscar por email
    Usuario findByEmail(String email);
    
    // Buscar por nombre
    Usuario findByNombre(String nombre);
    
    // Buscar solicitudes de maestros pendientes
    @Query("SELECT u FROM Usuario u WHERE u.solicitudMaestro = true AND u.estadoAprobacion = 'PENDIENTE'")
    List<Usuario> findSolicitudesMaestrosPendientes();
    
    // Buscar todos los maestros aprobados
    @Query("SELECT u FROM Usuario u JOIN u.roles r WHERE r.nombre = 'ROLE_MAESTRO' AND u.estadoAprobacion = 'APROBADO'")
    List<Usuario> findMaestrosAprobados();
}