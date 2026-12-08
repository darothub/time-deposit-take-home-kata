package org.ikigaidigital.timedeposit.adapter.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.ikigaidigital.timedeposit.application.TimeDepositService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/time-deposits")
class TimeDepositController {
    private final TimeDepositService service;

    TimeDepositController(TimeDepositService service) {
        this.service = service;
    }

    @Operation(summary = "Retrieve all time deposits, with their withdrawals")
    @GetMapping
    List<TimeDepositResponse> listAll() {
        return service.listAll().stream().map(TimeDepositResponse::from).toList();
    }

    @Operation(summary = "Update the balances of all time deposits")
    @PutMapping("/balances")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void updateBalances(
            @Parameter(description = "As-of date (yyyy-MM-dd). Defaults to today.")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        service.updateBalances(date != null ? date : LocalDate.now());
    }
}
