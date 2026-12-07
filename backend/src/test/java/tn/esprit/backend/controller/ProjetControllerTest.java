package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProjetControllerTest {

    private IProjetService service;
    private MockMvc mvc;
    private Projet entity;

    @BeforeEach
    void setUp() {
        service = mock(IProjetService.class);

        mvc = MockMvcBuilders
                .standaloneSetup(new ProjetController(service))
                .build();

        entity = new Projet();
        entity.setId(1L);
        entity.setSujet("Application Java");
    }

    @Test
    void addProjet() throws Exception {
        when(service.addProjet(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(post("/projet/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "sujet": "Application Java"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("Application Java"));

        verify(service).addProjet(any(Projet.class));
    }

    @Test
    void updateProjet() throws Exception {
        when(service.getProjetById(1L)).thenReturn(entity);

        when(service.updateProjet(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(put("/projet/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 1,
                                    "sujet": "Pipeline CI/CD"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.sujet").value("Pipeline CI/CD"));

        verify(service).updateProjet(any(Projet.class));
    }

    @Test
    void deleteProjet() throws Exception {
        mvc.perform(delete("/projet/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteProjet(1L);
    }

    @Test
    void getProjetById() throws Exception {
        when(service.getProjetById(1L)).thenReturn(entity);

        mvc.perform(get("/projet/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.sujet").value("Application Java"));

        verify(service).getProjetById(1L);
    }

    @Test
    void getAllProjets() throws Exception {
        when(service.getAllProjets()).thenReturn(List.of(entity));

        mvc.perform(get("/projet/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));

        verify(service).getAllProjets();
    }
}