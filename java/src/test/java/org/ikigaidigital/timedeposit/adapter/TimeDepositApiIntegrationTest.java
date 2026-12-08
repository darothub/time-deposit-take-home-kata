package org.ikigaidigital.timedeposit.adapter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class TimeDepositApiIntegrationTest {
    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    MockMvc mvc;
    @Autowired
    JdbcTemplate jdbc;

    @BeforeEach
    void resetSeedBalances() {
        jdbc.update("UPDATE timeDeposits SET lastInterestAppliedDate = NULL");
        jdbc.update("UPDATE timeDeposits SET balance = 1000.00 WHERE id = 1");
        jdbc.update("UPDATE timeDeposits SET balance = 1200.00 WHERE id = 2");
        jdbc.update("UPDATE timeDeposits SET balance = 10000.00 WHERE id = 3");
    }

    @Test
    void listsSeededDepositsWithWithdrawals() throws Exception {
        mvc.perform(get("/time-deposits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].planType").value("basic"))
                .andExpect(jsonPath("$[0].balance").value(1000.00))
                .andExpect(jsonPath("$[0].openedDate").value("2024-01-01"))
                .andExpect(jsonPath("$[0].lastInterestAppliedDate").doesNotExist())
                .andExpect(jsonPath("$[0].withdrawals[0].amount").value(50.00))
                .andExpect(jsonPath("$[1].withdrawals.length()").value(0));
    }

    @Test
    void updatesBalancesAsOfGivenDate() throws Exception {
        mvc.perform(put("/time-deposits/balances").param("date", "2024-03-01"))
                .andExpect(status().isNoContent());

        mvc.perform(get("/time-deposits"))
                .andExpect(jsonPath("$[0].balance").value(1000.83))
                .andExpect(jsonPath("$[1].balance").value(1203.00))
                .andExpect(jsonPath("$[2].balance").value(10041.67))
                .andExpect(jsonPath("$[0].lastInterestAppliedDate").value("2024-03-01"));
    }
}
