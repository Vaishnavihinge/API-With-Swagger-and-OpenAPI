package com.api.repository;

import com.api.model.Saree;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SareeRepository extends JpaRepository<Saree, Long> {

}
