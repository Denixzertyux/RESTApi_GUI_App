package com.example.demo.service;


import com.example.demo.entity.Invoices;
import com.example.demo.repository.BillingDetailsRepository;
import com.example.demo.repository.InvoicesRepository;
import com.example.demo.repository.PatientInsuranceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class BillingService {
    @Autowired
    private InvoicesRepository invoiceRepo;
    @Autowired private BillingDetailsRepository detailRepo;
    @Autowired private PatientInsuranceRepository insuranceRepo;

    public List<Invoices> getAllInvoices() {
        return invoiceRepo.findAll();
    }

    public List<Invoices> getUnpaidInvoices() {
        return invoiceRepo.findAll().stream()
                .filter(inv -> "Unpaid".equals(inv.getStatus()))
                .collect(Collectors.toList());
    }

    public Invoices markPaid(String id) {
        return invoiceRepo.findById(id).map(invoice -> {
            invoice.setStatus("Paid");
            return invoiceRepo.save(invoice);
        }).orElse(null);
    }

    public Invoices saveInvoice(Invoices invoice) {
        return invoiceRepo.save(invoice);
    }

    public Invoices updateInvoice(String id, Invoices invoice) {
        return invoiceRepo.findById(id).map(existing -> {
            existing.setPatientId(invoice.getPatientId());
            existing.setTotalAmount(invoice.getTotalAmount());
            existing.setStatus(invoice.getStatus());
            existing.setIssueDate(invoice.getIssueDate());
            return invoiceRepo.save(existing);
        }).orElse(null);
    }

    public void deleteInvoice(String id) {
        invoiceRepo.deleteById(id);
    }
}