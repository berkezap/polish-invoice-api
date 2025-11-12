package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TZwolnienie")
public class Zwolnienie {

    @XmlElement(name = "P_19N", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p19N;

    public Zwolnienie() {
    }

    public String getP19N() {
        return p19N;
    }

    public void setP19N(String p19N) {
        this.p19N = p19N;
    }
}

