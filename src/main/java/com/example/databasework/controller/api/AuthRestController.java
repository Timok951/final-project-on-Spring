package com.example.databasework.controller.api;

import com.example.databasework.dto.RegisterRequest;
import com.example.databasework.model.RoleEnum;
import com.example.databasework.model.RoleModel;
import com.example.databasework.model.UserModel;
import com.example.databasework.repository.RoleRepository;
import com.example.databasework.repository.UserRepository;
import com.example.databasework.service.UserService;  // ← ДОБАВЬ!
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
    private final UserService userService;  // ← ДОБАВЬ!

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) {
        logger.info("Регистрация: username={}, role={}", request.get("username"), request.get("role"));

        String username = request.get("username");
        String email = request.get("email");
        String password = request.get("password");
        String roleStr = request.get("role");

        if (username == null || email == null || password == null || roleStr == null) {
            return ResponseEntity.badRequest().body("Все поля обязательны");
        }

        if (password.length() < 6 || !password.matches(".*[!@#$%^&*()].*")) {
            return ResponseEntity.badRequest().body("Пароль: минимум 6 символов и 1 спецсимвол");
        }

        try {
            RoleEnum roleEnum = RoleEnum.valueOf(roleStr.toUpperCase());
            logger.info("RoleEnum: {}", roleEnum.name());  // ← .name() — ОК

            RoleModel role = roleRepository.findByName(roleEnum)
                    .orElseThrow(() -> new RuntimeException("Роль не найдена: " + roleEnum.name()));

            UserModel user = new UserModel();
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(passwordEncoder.encode(password));
            user.setRole(role);
            user.setEnabled(true);

            userService.saveUser(user);
            logger.info("Пользователь сохранён: {}", username);
            return ResponseEntity.ok("Пользователь зарегистрирован");

        } catch (IllegalArgumentException e) {
            logger.warn("Недопустимая роль: {}", roleStr);
            return ResponseEntity.badRequest().body("Недопустимая роль: " + roleStr);
        } catch (Exception e) {
            logger.error("Ошибка при регистрации", e);
            return ResponseEntity.status(500).body("Ошибка сервера: " + e.getMessage());
        }
    }

    // ЛОГИН
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> creds, HttpServletRequest request) {
        String username = creds.get("username");
        String password = creds.get("password");

        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );

            SecurityContextHolder.getContext().setAuthentication(auth);
            request.getSession().setAttribute(
                    HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                    SecurityContextHolder.getContext()
            );

            UserModel user = userRepository.findByUsername(username).get();

            logger.info("Вход: {} | Роль: {}", username, user.getRole().getName().name());  // ← .name()!
            return ResponseEntity.ok(Map.of(
                    "username", user.getUsername(),
                    "role", user.getRole().getName().name()  // ← .name()!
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
                "role", user.getRole().getName() // ← .name()!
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