package ec.edu.controller;

import ec.edu.model.AuditTrail;
import ec.edu.service.AuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
@Tag(name = "Audit Management", description = "API endpoints for audit trail management and reporting")
public class AuditController {

    @Autowired
    private AuditService auditService;

    @GetMapping("/audit/all")
    @Operation(summary = "Get All Audit Records", description = "Retrieve all audit records")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Audit records retrieved successfully"),
            @ApiResponse(responseCode = "403", description = "Access denied")
    })
    public ResponseEntity<List<AuditTrail>> getAllAudits() {

        List<AuditTrail> audits = auditService.getAllAudits();
        return ResponseEntity.ok(audits);
    }

    @GetMapping("/audit/action/{action}")
    
    @Operation(summary = "Get Audit Records by Action", description = "Retrieve audit records for a specific action")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Audit records retrieved successfully"),
        @ApiResponse(responseCode = "403", description = "Access denied", content = @Content)
    })
    public ResponseEntity<List<AuditTrail>> getAuditsByAction(
            @Parameter(description = "Action type", required = true) 
            @PathVariable String action) {
        
        List<AuditTrail> audits = auditService.getAuditsByAction(action);
        return ResponseEntity.ok(audits);
    }
}
