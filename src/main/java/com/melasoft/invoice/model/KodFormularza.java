package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TKodFormularza")
public class KodFormularza {

    @XmlValue
    private String value;

    @XmlAttribute(name = "kodSystemowy")
    private String kodSystemowy;

    @XmlAttribute(name = "wersjaSchemy")
    private String wersjaSchemy;

    public KodFormularza() {
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getKodSystemowy() {
        return kodSystemowy;
    }

    public void setKodSystemowy(String kodSystemowy) {
        this.kodSystemowy = kodSystemowy;
    }

    public String getWersjaSchemy() {
        return wersjaSchemy;
    }

    public void setWersjaSchemy(String wersjaSchemy) {
        this.wersjaSchemy = wersjaSchemy;
    }
}

