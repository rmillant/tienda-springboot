package com.portafolio.tienda;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
class SecurityAccessTest {

    @Autowired MockMvc mvc;

    @Test
    void adminRoute_requiresLogin() throws Exception {
        mvc.perform(get("/admin/products"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("http://localhost/login"));
    }

    @Test
    @WithMockUser(username = "client@test.cl", roles = {"CLIENT"})
    void adminRoute_forbiddenForClient() throws Exception {
        mvc.perform(get("/admin/products"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin@test.cl", roles = {"ADMIN"})
    void adminRoute_allowedForAdmin() throws Exception {
        mvc.perform(get("/admin/products"))
                .andExpect(status().isOk());
    }
}
