package com.webdev.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.webdev.models.entity.Photo;

@Repository
public interface PhotoRepository extends JpaRepository<Photo, Long> {

}
