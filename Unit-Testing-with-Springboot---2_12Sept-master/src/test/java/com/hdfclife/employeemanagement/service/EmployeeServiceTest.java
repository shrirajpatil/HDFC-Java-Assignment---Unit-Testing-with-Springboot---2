package com.hdfclife.employeemanagement.service;

import com.hdfclife.employeemanagement.model.Employee;
import com.hdfclife.employeemanagement.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    public void testGetEmployeeById_Found() {
        Employee employee = new Employee("Alice", "HR");
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);
        assertEquals("Alice", result.getName());
        assertEquals("HR", result.getDepartment());
    }

    @Test
    public void testGetEmployeeById_NotFound() {
        Mockito.when(employeeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> employeeService.getEmployeeById(1L));
    }

    @Test
    public void testGetEmployeesByDepartment() {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "HR"),
                new Employee("Bob", "HR")
        );

        Mockito.when(employeeRepository.findByDepartment("HR")).thenReturn(employees);

        List<Employee> result = employeeService.getEmployeesByDepartment("HR");

        assertEquals(2, result.size());
        assertEquals("Bob", result.get(1).getName());
    }
}

