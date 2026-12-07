package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class EntrepriseControllerTest {

    private IEntrepriseService service;
    private MockMvc mvc;
    private Entreprise entity;

    @BeforeEach
    void setUp() {
        service = mock(IEntrepriseService.class);
        mvc = MockMvcBuilders
                .standaloneSetup(new EntrepriseController(service))
                .build();

        entity = new Entreprise();
        entity.setId(1L);
        entity.setNom("Entreprise Alpha");
    }

    @Test
    void addEntreprise() throws Exception {
        when(service.addEntreprise(any(Entreprise.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(post("/entreprise/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "nom": "Entreprise Alpha",
                                    "adresse": "Tunis"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Entreprise Alpha"))
                .andExpect(jsonPath("$.adresse").value("Tunis"));

        verify(service).addEntreprise(any(Entreprise.class));
    }

    @Test
    void updateEntreprise() throws Exception {
        when(service.updateEntreprise(any(Entreprise.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(put("/entreprise/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 1,
                                    "nom": "Entreprise Beta",
                                    "adresse": "Sfax"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Entreprise Beta"))
                .andExpect(jsonPath("$.adresse").value("Sfax"));

        verify(service).updateEntreprise(any(Entreprise.class));
    }

    @Test
    void deleteEntreprise() throws Exception {
        mvc.perform(delete("/entreprise/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById() throws Exception {
        when(service.getEntrepriseById(1L)).thenReturn(entity);

        mvc.perform(get("/entreprise/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Entreprise Alpha"));

        verify(service).getEntrepriseById(1L);
    }

    @Test
    void getAllEntreprises() throws Exception {
        when(service.getAllEntreprises()).thenReturn(List.of(entity));

        mvc.perform(get("/entreprise/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));

        verify(service).getAllEntreprises();
    }

    @Test
    void corsAllowsAngularOrigin() throws Exception {
        when(service.getAllEntreprises()).thenReturn(List.of(entity));

        mvc.perform(get("/entreprise/all")
                        .header("Origin", "http://localhost:4200"))
                .andExpect(status().isOk())
                .andExpect(header().string(
                        "Access-Control-Allow-Origin",
                        "http://localhost:4200"));
    }

    @Test
    void corsRejectsUnknownOrigin() throws Exception {
        mvc.perform(get("/entreprise/all")
                        .header("Origin", "https://untrusted.example"))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }
}