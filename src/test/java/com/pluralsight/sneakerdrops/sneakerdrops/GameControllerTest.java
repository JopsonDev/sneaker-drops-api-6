package com.pluralsight.sneakerdrops.sneakerdrops;

import com.pluralsight.sneakerdrops.sneakerdrop.controllers.SneakerController;
import com.pluralsight.sneakerdrops.sneakerdrop.models.Brand;
import com.pluralsight.sneakerdrops.sneakerdrop.models.Sneaker;
import com.pluralsight.sneakerdrops.sneakerdrop.service.SneakerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SneakerController.class)
public class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SneakerService sneakerService;

    @Test
    void getAll_SneakerExists_ReturnsThenAsJson() throws Exception {
        // Arrange
        Sneaker sneaker = new Sneaker("Nike 5.0", 25.99, 2019, new Brand("Nike"));
        Sneaker sneaker1 = new Sneaker("olle 9.0", 29, 2009, new Brand("Samsung"));
        when(sneakerService.search(null, null, null, null, null, null)).thenReturn(List.of(sneaker, sneaker1));


        // Act - Assert
        mockMvc.perform(get("/api/sneakers")).andExpect(status().isOk()).andExpect(jsonPath("$.length").value(2))
                .andExpect(jsonPath("$[0].model").value("Nike 5.0"))
                .andExpect(jsonPath("$[1].model").value("olle 9.0"));

    }
}
