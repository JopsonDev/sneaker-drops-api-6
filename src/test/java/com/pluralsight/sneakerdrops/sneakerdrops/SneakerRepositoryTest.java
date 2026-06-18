package com.pluralsight.sneakerdrops.sneakerdrop;

import com.pluralsight.sneakerdrops.sneakerdrop.data.SneakerRepository;
import com.pluralsight.sneakerdrops.sneakerdrop.models.Brand;
import com.pluralsight.sneakerdrops.sneakerdrop.models.Sneaker;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class SneakerRepositoryTest {

    @Autowired
    private SneakerRepository sneakerRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void findById_AfterSave_ReturnsTheStoredSneaker() {
        // Arrange
        Brand nike = entityManager.persistAndFlush(new Brand("Nike"));
        Sneaker saved = entityManager.persistAndFlush(new Sneaker("apple 22", 60, 2020, nike));
        // Act
        Sneaker found = sneakerRepository.findById(saved.getId()).orElseThrow();
        // Assert
        assertEquals("apple 22", found.getModel());
        assertEquals(2022, found.getReleaseYear());
        assertEquals(60, found.getPrice(), 0.001);
    }
}



