package com.example.demo.controller;

import com.example.demo.entity.Invoices;
import com.example.demo.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billing")
@CrossOrigin(origins = "*") //
public class BillingController {

    @Autowired
    private BillingService billingService;

    @GetMapping
    public List<Invoices> getAll() {
        return billingService.getAllInvoices();
    }

    @GetMapping("/unpaid")
    public List<Invoices> getUnpaid() {
        return billingService.getUnpaidInvoices();
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<Invoices> markAsPaid(@PathVariable String id) {
        Invoices updated = billingService.markPaid(id);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Invoices create(@RequestBody Invoices invoice) {
        return billingService.saveInvoice(invoice);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Invoices> update(@PathVariable String id, @RequestBody Invoices invoice) {
        Invoices updated = billingService.updateInvoice(id, invoice);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        billingService.deleteInvoice(id);
        return ResponseEntity.noContent().build();
    }
}