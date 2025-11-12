package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TDaneKontaktowe")
public class DaneKontaktowe {

    @XmlElement(name = "Email", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String email;

    public DaneKontaktowe() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

