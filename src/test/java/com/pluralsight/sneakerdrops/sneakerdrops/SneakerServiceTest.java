package com.pluralsight.sneakerdrops.sneakerdrop;


import com.pluralsight.sneakerdrops.sneakerdrop.data.BrandRepository;
import com.pluralsight.sneakerdrops.sneakerdrop.data.SneakerRepository;
import com.pluralsight.sneakerdrops.sneakerdrop.models.Brand;
import com.pluralsight.sneakerdrops.sneakerdrop.models.Sneaker;
import com.pluralsight.sneakerdrops.sneakerdrop.service.SneakerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.hamcrest.Matchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class SneakerServiceTest {

    @Mock
    private SneakerRepository sneakerRepository;

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private SneakerService sneakerService;

    @Test
    void byId_MissingId_ReturnNull(){
        // Arrange
        when(sneakerRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Sneaker found = sneakerService.byId(99L);

        // Assert
        assertNull(found);
    }

    @Test
    void byId_ExsitingId_ReturnsTheSneaker(){
        // Arrange
        Sneaker sneaker = new Sneaker("Nike 5.0", 25.99, 2019, new Brand("Nike"));
        when(sneakerRepository.findById(1L)).thenReturn(Optional.empty());

        // Act
        Sneaker found = sneakerService.byId(1l);

        // Assert
        assertNull(found);
        assertEquals("Nike 5.0", found.getModel());
        assertEquals(25.99, found.getPrice());
    }

}
