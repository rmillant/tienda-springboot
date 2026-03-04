package com.portafolio.tienda.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.portafolio.tienda.model.AppUser;
import com.portafolio.tienda.model.Role;
import com.portafolio.tienda.repository.UserRepository;
import com.portafolio.tienda.web.dto.RegisterForm;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AppUser registerClient(RegisterForm form) {
        String email = form.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("El email ya está registrado.");
        }

        AppUser user = new AppUser(
                form.getFirstName().trim(),
                form.getLastName().trim(),
                email,
                passwordEncoder.encode(form.getPassword()),
                Role.CLIENT
        );

        return userRepository.save(user);
    }
}
