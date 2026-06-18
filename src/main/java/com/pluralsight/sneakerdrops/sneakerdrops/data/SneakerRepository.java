package com.pluralsight.sneakerdrops.sneakerdrop.data;

import com.pluralsight.sneakerdrops.sneakerdrop.models.Sneaker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SneakerRepository extends JpaRepository<Sneaker, Long> {

}
