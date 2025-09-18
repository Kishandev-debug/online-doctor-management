package com.example.doctorapp.repository;

import com.example.doctorapp.entity.HealthLog;
import com.example.doctorapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HealthLogRepository extends JpaRepository<HealthLog, Long> {
    List<HealthLog> findByPatient(User patient);
}
