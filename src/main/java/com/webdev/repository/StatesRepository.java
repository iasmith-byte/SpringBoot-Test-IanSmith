package com.webdev.repository;


import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;
import com.webdev.models.entity.States;

@Repository
public interface StatesRepository extends JpaRepository<States, Long> {
    States findByCode(String code);
    void deleteByCode(String code);
    void deleteById(@NonNull Long id);
}
