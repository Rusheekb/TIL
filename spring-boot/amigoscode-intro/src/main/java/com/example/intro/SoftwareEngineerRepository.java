package com.example.intro;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SoftwareEngineerRepository
    extends JpaRepository<SoftwareEngineer, Integer> {
    
}
