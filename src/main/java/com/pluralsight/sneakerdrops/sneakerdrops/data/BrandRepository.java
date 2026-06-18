package com.pluralsight.sneakerdrops.sneakerdrop.data;

import com.pluralsight.sneakerdrops.sneakerdrop.models.Brand;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BrandRepository extends JpaRepository<Brand, Long> {

}
