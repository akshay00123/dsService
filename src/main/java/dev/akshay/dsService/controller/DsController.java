package dev.akshay.dsService.controller;

import dev.akshay.dsService.entity.Expense;
import dev.akshay.dsService.model.DsRequest;
import dev.akshay.dsService.services.DsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class DsController {

    @Autowired
    private DsService dsService;

    @PostMapping("/v1/ds")
    public ResponseEntity<?> handleRequest(@RequestBody DsRequest dsRequest){
        return dsService.processRequest(dsRequest);
    }

    @GetMapping("/health")
    public ResponseEntity<Boolean> checkHealth(){
        return new ResponseEntity<>(true, HttpStatus.OK);
    }
}
