package com.melasoft.invoice.controller;

import com.melasoft.invoice.dto.InvoiceRequest;
import com.melasoft.invoice.dto.InvoiceResponse;
import com.melasoft.invoice.entity.InvoiceEntity;
import com.melasoft.invoice.service.InvoiceService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class InvoiceController {

    private static final Logger logger = LoggerFactory.getLogger(InvoiceController.class);

    @Autowired
    private InvoiceService invoiceService;

    /**
     * POST /api/invoices - Process and save Base64 encoded XML invoice
     * 
     * @param request Contains base64xml field
     * @return HTTP 201 Created with success message
     */
    @PostMapping("/invoices")
    public ResponseEntity<InvoiceResponse> saveInvoice(@Valid @RequestBody InvoiceRequest request) {
        logger.info("Received invoice request");
        
        try {
            // Process and save invoice
            InvoiceEntity savedEntity = invoiceService.processAndSaveInvoice(request.getBase64xml());
            
            // Create response
            InvoiceResponse response = new InvoiceResponse(
                "Invoice saved successfully",
                savedEntity.getId()
            );
            
            logger.info("Invoice processed successfully with ID: {}", savedEntity.getId());
            
            return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
                
        } catch (Exception e) {
            // Exceptions are handled by GlobalExceptionHandler
            logger.error("Error processing invoice", e);
            throw new RuntimeException(e);
        }
    }

    /**
     * GET /api/invoices - Health check endpoint
     */
    @GetMapping("/invoices")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Invoice API is running");
    }
}

