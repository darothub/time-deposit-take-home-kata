package org.ikigaidigital.timedeposit.adapter.web;

import jakarta.servlet.ServletException;
import org.ikigaidigital.timedeposit.application.FutureAsOfDateException;
import org.ikigaidigital.timedeposit.application.TimeDepositService;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class TimeDepositControllerErrorTest {
    private final TimeDepositService service = mock(TimeDepositService.class);
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new TimeDepositController(service)).build();

    @Test
    void futureAsOfDateMapsTo400() throws Exception {
        when(service.updateBalances(any(LocalDate.class))).thenThrow(new FutureAsOfDateException("too late"));

        mvc.perform(put("/time-deposits/balances"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("too late"));
    }

    @Test
    void unrelatedIllegalArgumentExceptionIsNotTurnedInto400() {
        when(service.updateBalances(any(LocalDate.class))).thenThrow(new IllegalArgumentException("bug"));

        // Unhandled, so it surfaces as a server error (the container renders 500), not a 400.
        ServletException e = assertThrows(ServletException.class,
                () -> mvc.perform(put("/time-deposits/balances")));
        assertInstanceOf(IllegalArgumentException.class, e.getCause());
    }
}
