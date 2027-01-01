package io.github.caiogessercc.ems.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

class EmployeeTest {

    @Test
    void shouldApplySalaryIncreaseRoundedToCents() {
        Employee employee = employee("2009.44", "Operador");

        employee.applySalaryIncrease(new BigDecimal("0.10"));

        assertEquals(new BigDecimal("2210.38"), employee.getSalary());
    }

    @Test
    void shouldRejectNegativeIncrease() {
        Employee employee = employee("2009.44", "Operador");

        assertThrows(IllegalArgumentException.class, () -> employee.applySalaryIncrease(new BigDecimal("-0.10")));
    }

    @Test
    void shouldRejectNegativeSalary() {
        assertThrows(IllegalArgumentException.class, () -> employee("-1.00", "Operador"));
    }

    @Test
    void shouldRejectBlankRole() {
        assertThrows(IllegalArgumentException.class, () -> employee("2009.44", " "));
    }

    private static Employee employee(String salary, String role) {
        return new Employee("Maria", LocalDate.of(2000, 10, 18), new BigDecimal(salary), role);
    }
}
