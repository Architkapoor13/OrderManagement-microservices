package com.inventory.inventory_service.repositories;

import com.inventory.inventory_service.entites.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long > {
}
