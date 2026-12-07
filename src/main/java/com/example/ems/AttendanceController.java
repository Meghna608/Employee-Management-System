
package com.example.ems;

import java.time.LocalDate;
import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin
public class AttendanceController {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceController(
            AttendanceRepository attendanceRepository,
            EmployeeRepository employeeRepository) {

        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }
    @GetMapping("/test")
    public String testAttendance() {
        return "Attendance API is working!";
    }

    // Mark attendance
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Attendance markAttendance(@RequestBody Attendance attendance) {

        Long employeeId = attendance.getEmployee().getId();
        LocalDate date = attendance.getDate();
        String status = attendance.getStatus();

        if (!List.of("Present", "Absent", "Leave").contains(status)) {
            throw new IllegalArgumentException("Invalid attendance status");
        }

        if (attendanceRepository.existsByEmployee_IdAndDate(employeeId, date)) {
            throw new IllegalArgumentException(
                "Attendance already marked for this employee on this date"
            );
        }

        var employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new IllegalArgumentException(
                    "Employee not found"
                ));

        attendance.setEmployee(employee);

        return attendanceRepository.save(attendance);
    }

    // View all attendance
    @GetMapping
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    // View attendance by date
    @GetMapping("/date/{date}")
    public List<Attendance> getByDate(@PathVariable LocalDate date) {
        return attendanceRepository.findByDate(date);
    }

    // View employee attendance history
    @GetMapping("/employee/{employeeId}")
    public List<Attendance> getEmployeeHistory(
            @PathVariable Long employeeId) {

        return attendanceRepository.findByEmployee_Id(employeeId);
    }
}
