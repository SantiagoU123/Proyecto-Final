package com.jainsport.web.service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.jainsport.web.dto.UsuarioRegistroDTO;
import com.jainsport.web.model.Rol;
import com.jainsport.web.model.Usuario;
import com.jainsport.web.repository.RolRepository;
import com.jainsport.web.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    /**
     * Registrar usuario
     */
    @Override
    public Usuario save(UsuarioRegistroDTO registroDTO) {

        // Obtener rol USER desde la base de datos
        Rol rolUser = rolRepository.findByNombre("ROLE_USER");

        // Si no existe, lo creamos UNA sola vez
        if (rolUser == null) {
            rolUser = new Rol("ROLE_USER");
            rolUser = rolRepository.save(rolUser);
        }

        Usuario usuario = new Usuario(
                registroDTO.getNombre(),
                registroDTO.getEmail(),
                passwordEncoder.encode(registroDTO.getPassword()),
                Collections.singletonList(rolUser)
        );

        return usuarioRepository.save(usuario);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(username);

        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario o contraseña inválidos");
        }

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                mapearRoles(usuario.getRoles())
        );
    }

    private Collection<? extends GrantedAuthority> mapearRoles(Collection<Rol> roles) {
        return roles.stream()
                .map(r -> new SimpleGrantedAuthority(r.getNombre()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public Usuario obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public void actualizarUsuario(Usuario usuario) {
        Usuario original = usuarioRepository.findById(usuario.getId()).orElse(null);

        if (original == null) return;

        // Mantener password si no cambia
        if (usuario.getPassword() == null || usuario.getPassword().isEmpty()) {
            usuario.setPassword(original.getPassword());
        } else {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }

        // Mantener roles
        usuario.setRoles(original.getRoles());

        usuarioRepository.save(usuario);
    }

    @Override
    public Usuario obtenerUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }
    /**
     * Guardar usuario con opción de maestro
     */
    @Override
    public Usuario save(UsuarioRegistroDTO registroDTO, boolean solicitudMaestro) {
        Rol rolUser = rolRepository.findByNombre("ROLE_USER");

        if (rolUser == null) {
            rolUser = new Rol("ROLE_USER");
            rolUser = rolRepository.save(rolUser);
        }

        Usuario usuario = new Usuario(
                registroDTO.getNombre(),
                registroDTO.getEmail(),
                passwordEncoder.encode(registroDTO.getPassword()),
                Collections.singletonList(rolUser)
        );

        // Configurar solicitud de maestro
        if (solicitudMaestro) {
            usuario.setSolicitudMaestro(true);
            usuario.setEstadoAprobacion("PENDIENTE");
        } else {
            usuario.setSolicitudMaestro(false);
            usuario.setEstadoAprobacion("APROBADO");
        }

        return usuarioRepository.save(usuario);
    }

    /**
     * Obtener solicitudes pendientes
     */
    @Override
    public List<Usuario> obtenerSolicitudesPendientes() {
        return usuarioRepository.findSolicitudesMaestrosPendientes();
    }

    /**
     * Aprobar solicitud de maestro
     */
    @Override
    public void aprobarMaestro(Long usuarioId) {
        Usuario usuario = obtenerUsuarioPorId(usuarioId);
        
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        // Obtener rol MAESTRO
        Rol rolMaestro = rolRepository.findByNombre("ROLE_MAESTRO");
        
        if (rolMaestro == null) {
            rolMaestro = new Rol("ROLE_MAESTRO");
            rolMaestro = rolRepository.save(rolMaestro);
        }

        // Agregar rol maestro a los roles del usuario
        usuario.getRoles().add(rolMaestro);
        usuario.setEstadoAprobacion("APROBADO");
        usuario.setSolicitudMaestro(false);

        usuarioRepository.save(usuario);
    }

    /**
     * Rechazar solicitud de maestro
     */
    @Override
    public void rechazarMaestro(Long usuarioId) {
        Usuario usuario = obtenerUsuarioPorId(usuarioId);
        
        if (usuario == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        usuario.setEstadoAprobacion("RECHAZADO");
        usuario.setSolicitudMaestro(false);

        usuarioRepository.save(usuario);
    }
}
