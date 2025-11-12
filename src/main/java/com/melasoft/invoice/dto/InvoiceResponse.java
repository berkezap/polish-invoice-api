package com.melasoft.invoice.dto;

public class InvoiceResponse {

    private String message;
    private Long invoiceId;

    public InvoiceResponse() {
    }

    public InvoiceResponse(String message) {
        this.message = message;
    }

    public InvoiceResponse(String message, Long invoiceId) {
        this.message = message;
        this.invoiceId = invoiceId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }
}

