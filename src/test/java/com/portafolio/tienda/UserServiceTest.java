package com.portafolio.tienda;

import com.portafolio.tienda.model.Role;
import com.portafolio.tienda.repository.UserRepository;
import com.portafolio.tienda.service.UserService;
import com.portafolio.tienda.web.dto.RegisterForm;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class UserServiceTest {

    @Autowired UserService userService;
    @Autowired UserRepository userRepository;
    @Autowired PasswordEncoder passwordEncoder;

    @Test
    @Transactional
    void registerClient_createsUserWithClientRole_andEncodedPassword() {
        String email = "juan+" + UUID.randomUUID() + "@test.cl";

        RegisterForm form = new RegisterForm();
        form.setFirstName("Juan");
        form.setLastName("Perez");
        form.setEmail(email);
        form.setPassword("123456");

        var user = userService.registerClient(form);

        assertNotNull(user.getId());
        assertEquals(Role.CLIENT, user.getRole());
        assertTrue(passwordEncoder.matches("123456", user.getPasswordHash()));
        assertTrue(userRepository.existsByEmailIgnoreCase(email));
    }
}
