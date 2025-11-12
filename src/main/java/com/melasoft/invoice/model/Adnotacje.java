package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TAdnotacje")
public class Adnotacje {

    @XmlElement(name = "P_16", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p16;

    @XmlElement(name = "P_17", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p17;

    @XmlElement(name = "P_18", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p18;

    @XmlElement(name = "P_18A", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p18A;

    @XmlElement(name = "Zwolnienie", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private Zwolnienie zwolnienie;

    @XmlElement(name = "NoweSrodkiTransportu", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private NoweSrodkiTransportu noweSrodkiTransportu;

    @XmlElement(name = "P_23", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p23;

    @XmlElement(name = "PMarzy", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private PMarzy pMarzy;

    public Adnotacje() {
    }

    // Getters and Setters
    public String getP16() { return p16; }
    public void setP16(String p16) { this.p16 = p16; }
    
    public String getP17() { return p17; }
    public void setP17(String p17) { this.p17 = p17; }

    public Zwolnienie getZwolnienie() { return zwolnienie; }
    public void setZwolnienie(Zwolnienie zwolnienie) { this.zwolnienie = zwolnienie; }
}

