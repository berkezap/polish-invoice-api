package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TFaWiersz")
public class FaWiersz {

    @XmlElement(name = "NrWierszaFa", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private Integer nrWierszaFa;

    @XmlElement(name = "P_7", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p7;

    @XmlElement(name = "P_8A", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p8A;

    @XmlElement(name = "P_8B", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p8B;

    @XmlElement(name = "P_9A", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p9A;

    @XmlElement(name = "P_11", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p11;

    @XmlElement(name = "P_12", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p12;

    public FaWiersz() {
    }

    public Integer getNrWierszaFa() {
        return nrWierszaFa;
    }

    public void setNrWierszaFa(Integer nrWierszaFa) {
        this.nrWierszaFa = nrWierszaFa;
    }

    public String getP7() {
        return p7;
    }

    public void setP7(String p7) {
        this.p7 = p7;
    }

    public String getP8A() {
        return p8A;
    }

    public void setP8A(String p8A) {
        this.p8A = p8A;
    }

    public String getP8B() {
        return p8B;
    }

    public void setP8B(String p8B) {
        this.p8B = p8B;
    }

    public String getP9A() {
        return p9A;
    }

    public void setP9A(String p9A) {
        this.p9A = p9A;
    }

    public String getP11() {
        return p11;
    }

    public void setP11(String p11) {
        this.p11 = p11;
    }

    public String getP12() {
        return p12;
    }

    public void setP12(String p12) {
        this.p12 = p12;
    }
}

