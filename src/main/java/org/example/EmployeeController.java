package org.example;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class EmployeeController {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Get all employees
    @GetMapping("/employees")
    public List<Map<String, Object>> getAllEmployees() {
        return jdbcTemplate.queryForList("SELECT * FROM EMPLOYEES");
    }

    // Get employee by ID
    @GetMapping("/employees/{id}")
    public Map<String, Object> getEmployeeById(@PathVariable("id") int id) {
        return jdbcTemplate.queryForMap("SELECT * FROM EMPLOYEES WHERE ID = ?", id);
    }

    // Count employees
    @GetMapping("/employees/count")
    public int countEmployees() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM EMPLOYEES", Integer.class);
    }
}