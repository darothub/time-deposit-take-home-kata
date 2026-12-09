package org.ikigaidigital.timedeposit.adapter.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.ikigaidigital.timedeposit.application.FutureAsOfDateException;
import org.ikigaidigital.timedeposit.application.TimeDepositService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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

    @Operation(
            summary = "Update the balances of all time deposits",
            description = "Credits one month of interest to each deposit as of the given date. "
                    + "Deposits already credited for that month are skipped. "
                    + "Replies 200 with the number of deposits credited by this call, "
                    + "or 400 if the date is in the future."
    )
    @PutMapping("/balances")
    UpdateBalancesResponse updateBalances(
            @Parameter(description = "As-of date (yyyy-MM-dd). Defaults to today. Must not be in the future.")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date
    ) {
        return new UpdateBalancesResponse(service.updateBalances(date != null ? date : LocalDate.now()));
    }

    @ExceptionHandler(FutureAsOfDateException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    Map<String, String> badRequest(FutureAsOfDateException e) {
        return Map.of("error", e.getMessage());
    }
}
