package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TPMarzy")
public class PMarzy {

    @XmlElement(name = "P_PMarzyN", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String pPMarzyN;

    public PMarzy() {
    }

    public String getpPMarzyN() {
        return pPMarzyN;
    }

    public void setpPMarzyN(String pPMarzyN) {
        this.pPMarzyN = pPMarzyN;
    }
}

