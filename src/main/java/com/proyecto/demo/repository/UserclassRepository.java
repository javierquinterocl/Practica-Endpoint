package com.proyecto.demo.repository;

import com.proyecto.demo.model.Userclass;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;




public interface UserclassRepository extends JpaRepository<Userclass, Long> {
    Optional<Userclass> findByEmail(String email);

}
