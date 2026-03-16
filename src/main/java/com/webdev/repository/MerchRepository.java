package com.webdev.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.webdev.models.entity.Merch;

@Repository
public interface MerchRepository extends JpaRepository<Merch, Long> {

}
