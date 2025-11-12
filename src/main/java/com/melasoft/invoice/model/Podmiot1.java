package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TPodmiot1")
public class Podmiot1 {

    @XmlElement(name = "DaneIdentyfikacyjne", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private DaneIdentyfikacyjne daneIdentyfikacyjne;

    @XmlElement(name = "Adres", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private Adres adres;

    @XmlElement(name = "DaneKontaktowe", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private DaneKontaktowe daneKontaktowe;

    public Podmiot1() {
    }

    public DaneIdentyfikacyjne getDaneIdentyfikacyjne() {
        return daneIdentyfikacyjne;
    }

    public void setDaneIdentyfikacyjne(DaneIdentyfikacyjne daneIdentyfikacyjne) {
        this.daneIdentyfikacyjne = daneIdentyfikacyjne;
    }

    public Adres getAdres() {
        return adres;
    }

    public void setAdres(Adres adres) {
        this.adres = adres;
    }

    public DaneKontaktowe getDaneKontaktowe() {
        return daneKontaktowe;
    }

    public void setDaneKontaktowe(DaneKontaktowe daneKontaktowe) {
        this.daneKontaktowe = daneKontaktowe;
    }
}

