package io.github.caiogessercc.ems.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class PersonTest {

    private static final LocalDate BIRTH_DATE = LocalDate.of(2000, 10, 18);

    @Test
    void shouldTrimName() {
        assertEquals("Maria", new Person("  Maria  ", BIRTH_DATE).getName());
    }

    @Test
    void shouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Person("   ", BIRTH_DATE));
    }

    @Test
    void shouldRejectMissingBirthDate() {
        assertThrows(IllegalArgumentException.class, () -> new Person("Maria", null));
    }

    @Test
    void shouldRejectFutureBirthDate() {
        LocalDate future = LocalDate.now().plusYears(1);

        assertThrows(IllegalArgumentException.class, () -> new Person("Maria", future));
    }
}
