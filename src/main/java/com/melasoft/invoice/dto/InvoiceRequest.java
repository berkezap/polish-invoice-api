package com.melasoft.invoice.dto;

import jakarta.validation.constraints.NotBlank;

public class InvoiceRequest {

    @NotBlank(message = "base64xml field is required")
    private String base64xml;

    public InvoiceRequest() {
    }

    public InvoiceRequest(String base64xml) {
        this.base64xml = base64xml;
    }

    public String getBase64xml() {
        return base64xml;
    }

    public void setBase64xml(String base64xml) {
        this.base64xml = base64xml;
    }

    @Override
    public String toString() {
        return "InvoiceRequest{" +
                "base64xml='" + (base64xml != null ? base64xml.substring(0, Math.min(50, base64xml.length())) + "..." : "null") + '\'' +
                '}';
    }
}

