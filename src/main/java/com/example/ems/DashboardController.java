
package com.example.ems;

import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    private final EmployeeRepository repository;
    private final AttendanceRepository attendanceRepository;

    public DashboardController(
            EmployeeRepository repository,
            AttendanceRepository attendanceRepository) {
        this.repository = repository;
        this.attendanceRepository = attendanceRepository;
    }

    @GetMapping
    public Map<String, Object> getDashboard() {

        List<Employee> employees = repository.findAll();

        long totalEmployees = employees.size();

        long totalDepartments = employees.stream()
                .map(Employee::getDepartment)
                .filter(d -> d != null && !d.trim().isEmpty())
                .distinct()
                .count();

        double averageSalary = employees.stream()
                .filter(e -> e.getSalary() != null)
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        List<Employee> recentEmployees = employees.stream()
                .sorted(Comparator.comparing(
                    Employee::getJoiningDate,
                    Comparator.nullsLast(Comparator.reverseOrder())
                ))
                .limit(5)
                .collect(Collectors.toList());

        LocalDate today = LocalDate.now();

        List<Attendance> todayAttendance =
                attendanceRepository.findByDate(today);

        long presentCount = todayAttendance.stream()
                .filter(a -> "Present".equalsIgnoreCase(a.getStatus()))
                .count();

        long absentCount = todayAttendance.stream()
                .filter(a -> "Absent".equalsIgnoreCase(a.getStatus()))
                .count();

        long leaveCount = todayAttendance.stream()
                .filter(a -> "Leave".equalsIgnoreCase(a.getStatus()))
                .count();

        Map<String, Object> result = new HashMap<>();

        result.put("totalEmployees", totalEmployees);
        result.put("totalDepartments", totalDepartments);
        result.put("averageSalary", averageSalary);
        result.put("recentEmployees", recentEmployees);

        result.put("presentCount", presentCount);
        result.put("absentCount", absentCount);
        result.put("leaveCount", leaveCount);
        result.put("totalAttendanceRecords", attendanceRepository.count());

        return result;
    }
}
