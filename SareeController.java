package com.api.controller;

import com.api.model.Saree;
import com.api.service.SareeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sarees")
public class SareeController {

    private final SareeService sareeService;

    public SareeController(SareeService sareeService) {
        this.sareeService = sareeService;
    }

    @Operation(summary = "Get all sarees", description = "Fetch all sarees from database")
    @GetMapping
    public List<Saree> getAllSarees(){
        return sareeService.getAllSarees();
    }

    @Operation(summary = "All saree", description = "Add new saree to database")
    @PostMapping
    public Saree addSaree(@Parameter(description = "Saree object to be added") @RequestBody Saree saree) {
        return sareeService.saveSaree(saree);
    }

}
