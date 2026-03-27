package com.webdev.repository;

import com.webdev.models.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileRepository extends JpaRepository<File, Long> {

    List<File> findByName(String name);

    String name(String name);

    List<File> findByCategory(String category);
}
