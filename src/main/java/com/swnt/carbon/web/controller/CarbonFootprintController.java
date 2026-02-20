package com.swnt.carbon.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swnt.carbon.application.dto.CalculateCarbonFootprintRequest;
import com.swnt.carbon.application.dto.CalculateCarbonFootprintResponse;
import com.swnt.carbon.application.service.CarbonFootprintApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/carbon-footprint")
@Validated
public class CarbonFootprintController {

    private final CarbonFootprintApplicationService applicationService;

    public CarbonFootprintController(CarbonFootprintApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping(value = "/calculate", consumes = "application/json", produces = "application/json")
    public ResponseEntity<CalculateCarbonFootprintResponse> calculate(@Valid @RequestBody CalculateCarbonFootprintRequest request) {
        CalculateCarbonFootprintResponse response = applicationService.calculate(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
