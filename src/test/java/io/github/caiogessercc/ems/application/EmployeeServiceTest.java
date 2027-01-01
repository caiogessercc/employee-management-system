package io.github.caiogessercc.ems.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import io.github.caiogessercc.ems.domain.Employee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class EmployeeServiceTest {

    private final EmployeeService service = new EmployeeService();
    private List<Employee> employees;

    @BeforeEach
    void setUp() {
        employees = new ArrayList<>(List.of(
            employee("Maria", LocalDate.of(2000, 10, 18), "2000.00", "Operador"),
            employee("Caio", LocalDate.of(1961, 5, 2), "5000.00", "Coordenador"),
            employee("Heitor", LocalDate.of(1999, 12, 19), "1500.00", "Operador")));
    }

    @Test
    void shouldRemoveEmployeeByNameIgnoringCase() {
        service.removeByName(employees, "maria");

        assertEquals(List.of("Caio", "Heitor"), names(employees));
    }

    @Test
    void shouldApplyIncreaseToEveryEmployee() {
        service.applySalaryIncrease(employees, new BigDecimal("0.10"));

        assertEquals(List.of(new BigDecimal("2200.00"), new BigDecimal("5500.00"), new BigDecimal("1650.00")), employees.stream().map(Employee::getSalary).toList());
    }

    @Test
    void shouldGroupEmployeesByRole() {
        Map<String, List<Employee>> grouped = service.groupByRole(employees);

        assertEquals(List.of("Maria", "Heitor"), names(grouped.get("Operador")));
        assertEquals(List.of("Caio"), names(grouped.get("Coordenador")));
    }

    @Test
    void shouldFilterEmployeesByBirthMonth() {
        assertEquals(List.of("Maria", "Heitor"), names(service.filterByBirthMonth(employees, Month.OCTOBER, Month.DECEMBER)));
    }

    @Test
    void shouldFindOldestEmployee() {
        assertEquals("Caio", service.findOldest(employees).getName());
    }

    @Test
    void shouldFailToFindOldestInEmptyList() {
        assertThrows(IllegalStateException.class, () -> service.findOldest(List.of()));
    }

    @Test
    void shouldSortEmployeesByName() {
        assertEquals(List.of("Caio", "Heitor", "Maria"), names(service.sortByName(employees)));
    }

    @Test
    void shouldCalculateTotalSalary() {
        assertEquals(new BigDecimal("8500.00"), service.calculateTotalSalary(employees));
    }

    @Test
    void shouldCalculateHowManyMinimumWagesEachEmployeeEarns() {
        Map<String, BigDecimal> minimumWages = service.calculateMinimumWages(employees, new BigDecimal("1000.00"));

        assertEquals(Map.of("Maria", new BigDecimal("2.00"), "Caio", new BigDecimal("5.00"), "Heitor", new BigDecimal("1.50")), minimumWages);
    }

    private static Employee employee(String name, LocalDate birthDate, String salary, String role) {
        return new Employee(name, birthDate, new BigDecimal(salary), role);
    }

    private static List<String> names(List<Employee> employees) {
        return employees.stream().map(Employee::getName).toList();
    }
}
