package com.itsqmet.trabajo_en_clase.controller;

import com.itsqmet.trabajo_en_clase.model.Usuario;
import com.itsqmet.trabajo_en_clase.service.UsuarioService;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.hibernate.engine.jdbc.mutation.spi.Binding;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")

public class AuthCotroller {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(
            @Valid@RequestBody Usuario usuario,
            BindingResult result){
        if (result.hasErrors()){
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(e ->
                    errores.put(e.getField(),e.getDefaultMessage()));
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
        }

        return usuarioService.registrar(usuario)
                .map(error -> ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("error",error)))
                .orElse(ResponseEntity.status(HttpStatus.CREATED)
                        .body(Map.of("mensaje", "Usuario reguistrado correctamente")));
    }

@PostMapping("/login")
    public ResponseEntity<?>login(
            @RequestBody Map<String , String> credenciales,
            HttpServletRequest request){

        String username = credenciales.get("username");
        String contraseña=credenciales.get("contraseña");

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username,contraseña)
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);

            HttpSession session= request.getSession(true);
            session.setAttribute(
                    "SPRING_SECURITY_CONTEXT",
                    SecurityContextHolder.getContext()
            );
            return ResponseEntity.ok(Map.of(
                    "mesaje","Login exitoso",
                    "usuario", username,
                    "sessionId", session.getId()
            ));
        }catch (AuthenticationException e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Username o contraseña incorrecta"));
                    }
}

        @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request){
        HttpSession session = request.getSession(false);

        if (session != null){
            session.invalidate();
            }
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(Map.of("mesaje", "seseion cerrada correctamente"));
        }



}
