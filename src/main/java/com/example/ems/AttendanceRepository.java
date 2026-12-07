
package com.example.ems;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    List<Attendance> findByDate(LocalDate date);

    List<Attendance> findByEmployee_Id(Long employeeId);

    boolean existsByEmployee_IdAndDate(
        Long employeeId, LocalDate date
    );
}
