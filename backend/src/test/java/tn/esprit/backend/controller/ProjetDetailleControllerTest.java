package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProjetDetailleControllerTest {

    private IProjetDetailleService service;
    private MockMvc mvc;
    private ProjetDetaille entity;

    @BeforeEach
    void setUp() {
        service = mock(IProjetDetailleService.class);

        mvc = MockMvcBuilders
                .standaloneSetup(new ProjetDetailleController(service))
                .build();

        entity = new ProjetDetaille();
        entity.setId(1L);
        entity.setDescription("Premiere version");
    }

    @Test
    void addProjetDetaille() throws Exception {
        when(service.addProjetDetaille(any(ProjetDetaille.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(post("/projet-detaille/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "description": "Premiere version",
                                    "technologie": "Java",
                                    "coutProvisoire": 1000,
                                    "dateDebut": "2026-12-07"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Premiere version"))
                .andExpect(jsonPath("$.technologie").value("Java"))
                .andExpect(jsonPath("$.coutProvisoire").value(1000))
                .andExpect(jsonPath("$.dateDebut").isNotEmpty());

        verify(service).addProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void updateProjetDetaille() throws Exception {
        when(service.getProjetDetailleById(1L))
                .thenReturn(entity);

        when(service.updateProjetDetaille(any(ProjetDetaille.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(put("/projet-detaille/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 1,
                                    "description": "Deuxieme version",
                                    "technologie": "Spring Boot",
                                    "coutProvisoire": 1500,
                                    "dateDebut": "2026-12-08"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.description").value("Deuxieme version"))
                .andExpect(jsonPath("$.technologie").value("Spring Boot"))
                .andExpect(jsonPath("$.coutProvisoire").value(1500))
                .andExpect(jsonPath("$.dateDebut").isNotEmpty());

        verify(service).updateProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void deleteProjetDetaille() throws Exception {
        mvc.perform(delete("/projet-detaille/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById() throws Exception {
        when(service.getProjetDetailleById(1L))
                .thenReturn(entity);

        mvc.perform(get("/projet-detaille/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.description").value("Premiere version"));

        verify(service).getProjetDetailleById(1L);
    }

    @Test
    void getAllProjetsDetailles() throws Exception {
        when(service.getAllProjetsDetailles())
                .thenReturn(List.of(entity));

        mvc.perform(get("/projet-detaille/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));

        verify(service).getAllProjetsDetailles();
    }

    @Test
    void getProjetDetaillesByProjet() throws Exception {
        when(service.getProjetDetaillesByProjet(2L))
                .thenReturn(List.of(entity));

        mvc.perform(get("/projet-detaille/by-projet/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));

        verify(service).getProjetDetaillesByProjet(2L);
    }

    @Test
    void assignProjetDetailleToProjet() throws Exception {
        when(service.assignProjetDetailleToProjet(1L, 2L))
                .thenReturn(entity);

        mvc.perform(put("/projet-detaille/assign-projet/1/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(service).assignProjetDetailleToProjet(1L, 2L);
    }
}