package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TAdres")
public class Adres {

    @XmlElement(name = "KodKraju", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String kodKraju;

    @XmlElement(name = "AdresL1", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String adresL1;

    public Adres() {
    }

    public String getKodKraju() {
        return kodKraju;
    }

    public void setKodKraju(String kodKraju) {
        this.kodKraju = kodKraju;
    }

    public String getAdresL1() {
        return adresL1;
    }

    public void setAdresL1(String adresL1) {
        this.adresL1 = adresL1;
    }
}

