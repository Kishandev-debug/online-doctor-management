package com.example.doctorapp.repository;

import com.example.doctorapp.entity.Report;
import com.example.doctorapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByPatient(User patient);
}
