package com.example.demo;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.Pet;
import com.example.demo.model.User;
import com.example.demo.service.PetService;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    @Autowired
    private UserService userService;

    @MockitoBean
    @Autowired
    private PetService petService;

    @Test
    void shouldReturnExistingUser() throws Exception {
        var user = new User();
        user.setId(1L);
        user.setLogin("Spring");
        user.setEmail("Author@mail.ri");
        user.setAge(97);

        when(userService.getUserById(1L)).thenReturn(user);
        when(userService.getUserById(999L)).thenThrow(new UserNotFoundException("нет такого"));
        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.login").value("Spring"))
                .andExpect(jsonPath("$.age").value(97));
        mockMvc.perform(get("/api/users/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnPet() throws Exception {
        var pet = new Pet();
        pet.setId(1L);
        pet.setName("Spring");

        User user = new User();
        user.setId(1L);
        user.setPets(new ArrayList<>(List.of(pet)));

        when(userService.givePetToUser(eq(1L), any(Pet.class))).thenReturn(user);
        mockMvc.perform(put("/api/users/1/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                    {"name": "Spring"}
                                  """))
                        .andExpect(status().isOk())
                        .andExpect(jsonPath("$.pets").isNotEmpty())
                        .andExpect(jsonPath("$.pets[0].name").value("Spring"));
    }

    @Test
    void shouldReturnPetValidationFail() throws Exception {
        mockMvc.perform(put("/api/users/1/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                    {"name": ""}
                                  """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnSuccessDeleteUser() throws Exception {
        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturnSuccessDeletePet() throws Exception {
        User userWithPet = new User();
        userWithPet.setId(1L);
        userWithPet.setLogin("Spring");
        Pet pet = new Pet();
        pet.setId(1L);
        pet.setName("Pes");
        pet.setOwner(userWithPet);
        userWithPet.setPets(new ArrayList<>(List.of(pet)));

        when(userService.givePetToUser(eq(1L), any(Pet.class))).thenReturn(userWithPet);

        mockMvc.perform(put("/api/users/1/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                    {"name": "Pes"}
                                  """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pets[0].name").value("Pes"));

        mockMvc.perform(delete("/api/users/pets/1"))
                .andExpect(status().isNoContent());
        verify(petService).deletePet(1L);

        User userWithoutPets = new User();
        userWithoutPets.setId(1L);
        userWithoutPets.setLogin("Spring");
        userWithoutPets.setPets(new ArrayList<>());
        when(userService.getUserById(1L)).thenReturn(userWithoutPets);

        mockMvc.perform(get("/api/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pets").isEmpty());
    }
}
