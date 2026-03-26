package com.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Operation(summary = "Admin API", description = "Only admin can access")
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Admin Dashboard";
    }
}
