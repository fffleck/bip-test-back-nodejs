package com.company.pix.controller;

import com.company.pix.service.PixPaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/pix")
public class PixPaymentController {

    private final PixPaymentService service;

    public PixPaymentController(PixPaymentService service) {
        this.service = service;
    }

    @PatchMapping("/{id}/start-processing")
    public ResponseEntity<Void> startProcessing(@PathVariable UUID id) {

        boolean started = service.tryStartProcessing(id);

        if (!started) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(
        @PathVariable UUID id,
        @RequestBody StatusUpdateRequest request
    ) {
        service.updateStatus(id, request.status());
        return ResponseEntity.ok().build();
    }
}
