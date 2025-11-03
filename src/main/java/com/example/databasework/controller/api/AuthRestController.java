package com.example.databasework.controller.api;

import com.example.databasework.dto.RegisterRequest;
import com.example.databasework.model.RoleModel;
import com.example.databasework.model.UserModel;
import com.example.databasework.repository.RoleRepository;
import com.example.databasework.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthRestController {

    private static final Logger logger = LoggerFactory.getLogger(AuthRestController.class);

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    // РЕГИСТРАЦИЯ
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Пользователь существует"));
        }

        RoleModel role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Роль не найдена"));

        UserModel user = new UserModel();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        userRepository.save(user);

        logger.info("Пользователь {} зарегистрирован", user.getUsername());
        return ResponseEntity.ok(Map.of("message", "Регистрация успешна"));
    }

    // ЛОГИН — СОЗДАЁТ СЕССИЮ!
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> creds, HttpServletRequest request) {
        String username = creds.get("username");
        String password = creds.get("password");

        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            // ← ДОБАВЬ ЭТО!
            SecurityContextHolder.getContext().setAuthentication(auth);
            request.getSession().setAttribute(
                    HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                    SecurityContextHolder.getContext()
            );
            SecurityContextHolder.getContext().setAuthentication(auth);

            // СЕССИЯ СОЗДАНА АВТОМАТИЧЕСКИ → JSESSIONID В КУКАХ!
            UserModel user = userRepository.findByUsername(username).get();

            logger.info("Вход: {} | Роль: {}", username, user.getRole().getName());
            return ResponseEntity.ok(Map.of(
                    "username", user.getUsername(),
                    "role", user.getRole().getName()
            ));


        } catch (Exception e) {
            return ResponseEntity.status(401).body(Map.of("error", "Неверный логин/пароль"));
        }
    }

    // ТЕКУЩИЙ ПОЛЬЗОВАТЕЛЬ
    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication auth) {
        if (auth == null) return ResponseEntity.status(401).body(Map.of("error", "Не авторизован"));

        UserModel user = userRepository.findByUsername(auth.getName()).get();
        return ResponseEntity.ok(Map.of(
                "username", user.getUsername(),
                "role", user.getRole().getName()
        ));
    }

    // ВЫХОД
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        request.getSession().invalidate();
        SecurityContextHolder.clearContext();
        logger.info("Выход выполнен");
        return ResponseEntity.ok(Map.of("message", "Выход успешен"));
    }
}