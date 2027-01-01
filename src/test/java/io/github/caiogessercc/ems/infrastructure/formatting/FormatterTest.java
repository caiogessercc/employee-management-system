package io.github.caiogessercc.ems.infrastructure.formatting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

class FormatterTest {

    @Test
    void shouldFormatDateInBrazilianPattern() {
        assertEquals("18/10/2000", Formatter.formatDate(LocalDate.of(2000, 10, 18)));
    }

    @Test
    void shouldFormatMoneyInBrazilianPattern() {
        assertEquals("1.234,50", Formatter.formatMoney(new BigDecimal("1234.5")));
    }

    @Test
    void shouldRejectMissingValues() {
        assertThrows(IllegalArgumentException.class, () -> Formatter.formatDate(null));
        assertThrows(IllegalArgumentException.class, () -> Formatter.formatMoney(null));
    }
}
