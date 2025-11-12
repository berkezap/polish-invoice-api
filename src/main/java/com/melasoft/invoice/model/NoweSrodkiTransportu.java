package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TNoweSrodkiTransportu")
public class NoweSrodkiTransportu {

    @XmlElement(name = "P_22N", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p22N;

    public NoweSrodkiTransportu() {
    }

    public String getP22N() {
        return p22N;
    }

    public void setP22N(String p22N) {
        this.p22N = p22N;
    }
}

