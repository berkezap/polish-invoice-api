package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TDaneIdentyfikacyjne")
public class DaneIdentyfikacyjne {

    @XmlElement(name = "NIP", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private String nip;

    @XmlElement(name = "Nazwa", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private String nazwa;

    public DaneIdentyfikacyjne() {
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }
}

