package kz.flowai.controller;

import jakarta.validation.Valid;
import kz.flowai.dto.LeadRequest;
import kz.flowai.model.Lead;
import kz.flowai.service.LeadService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping
    public ResponseEntity<Lead> create(@Valid @RequestBody LeadRequest request) {
        Lead lead = leadService.createLead(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(lead);
    }

    /**
     * Простой список заявок — в реальном проекте закрывается авторизацией (Spring Security).
     */
    @GetMapping
    public List<Lead> list() {
        return leadService.findAll();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Lead> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        String statusValue = body.get("status");
        if (statusValue == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            Lead.LeadStatus status = Lead.LeadStatus.valueOf(statusValue.toUpperCase());
            Lead updated = leadService.updateStatus(id, status);
            if (updated == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().build();
        }
    }
}
