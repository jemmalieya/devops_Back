package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class EquipeControllerTest {

    private IEquipeService service;
    private MockMvc mvc;
    private Equipe entity;

    @BeforeEach
    void setUp() {
        service = mock(IEquipeService.class);

        mvc = MockMvcBuilders
                .standaloneSetup(new EquipeController(service))
                .build();

        entity = new Equipe();
        entity.setId(1L);
        entity.setNom("Equipe Alpha");
    }

    @Test
    void addEquipe() throws Exception {
        when(service.addEquipe(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(post("/equipe/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "nom": "Equipe Alpha",
                                    "specialite": "Java"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Equipe Alpha"))
                .andExpect(jsonPath("$.specialite").value("Java"));

        verify(service).addEquipe(any(Equipe.class));
    }

    @Test
    void updateEquipe() throws Exception {
        when(service.getEquipeById(1L)).thenReturn(entity);

        when(service.updateEquipe(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(put("/equipe/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "id": 1,
                                    "nom": "Equipe Beta",
                                    "specialite": "DevOps"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Equipe Beta"))
                .andExpect(jsonPath("$.specialite").value("DevOps"));

        verify(service).updateEquipe(any(Equipe.class));
    }

    @Test
    void deleteEquipe() throws Exception {
        mvc.perform(delete("/equipe/delete/1"))
                .andExpect(status().isOk());

        verify(service).deleteEquipe(1L);
    }

    @Test
    void getEquipeById() throws Exception {
        when(service.getEquipeById(1L)).thenReturn(entity);

        mvc.perform(get("/equipe/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Equipe Alpha"));

        verify(service).getEquipeById(1L);
    }

    @Test
    void getAllEquipes() throws Exception {
        when(service.getAllEquipes()).thenReturn(List.of(entity));

        mvc.perform(get("/equipe/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));

        verify(service).getAllEquipes();
    }

    @Test
    void getEquipesByEntreprise() throws Exception {
        when(service.getEquipesByEntreprise(2L))
                .thenReturn(List.of(entity));

        mvc.perform(get("/equipe/by-entreprise/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));

        verify(service).getEquipesByEntreprise(2L);
    }

    @Test
    void assignEquipeToEntreprise() throws Exception {
        when(service.assignEquipeToEntreprise(1L, 2L))
                .thenReturn(entity);

        mvc.perform(put("/equipe/assign-entreprise/1/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(service).assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    void assignEquipeToProjet() throws Exception {
        when(service.assignEquipeToProjet(1L, 3L))
                .thenReturn(entity);

        mvc.perform(put("/equipe/assign-projet/1/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(service).assignEquipeToProjet(1L, 3L);
    }
}