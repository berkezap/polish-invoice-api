package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TFa")
public class Fa {

    @XmlElement(name = "KodWaluty", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String kodWaluty;

    @XmlElement(name = "P_1", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private String p1;

    @XmlElement(name = "P_2", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private String p2;

    @XmlElement(name = "P_13_1", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p131;

    @XmlElement(name = "P_14_1", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p141;

    @XmlElement(name = "P_13_2", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p132;

    @XmlElement(name = "P_14_2", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p142;

    @XmlElement(name = "P_13_3", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p133;

    @XmlElement(name = "P_14_3", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p143;

    @XmlElement(name = "P_13_4", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p134;

    @XmlElement(name = "P_14_4", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p144;

    @XmlElement(name = "P_13_5", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p135;

    @XmlElement(name = "P_13_7", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p137;

    @XmlElement(name = "P_15", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String p15;

    @XmlElement(name = "Adnotacje", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private Adnotacje adnotacje;

    @XmlElement(name = "RodzajFaktury", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String rodzajFaktury;

    @XmlElement(name = "FaWiersz", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private List<FaWiersz> faWiersz;

    public Fa() {
    }

    public String getKodWaluty() {
        return kodWaluty;
    }

    public void setKodWaluty(String kodWaluty) {
        this.kodWaluty = kodWaluty;
    }

    public String getP1() {
        return p1;
    }

    public void setP1(String p1) {
        this.p1 = p1;
    }

    public String getP2() {
        return p2;
    }

    public void setP2(String p2) {
        this.p2 = p2;
    }

    // Diğer getter/setter'lar için kısaltılmış...
    public String getP131() { return p131; }
    public void setP131(String p131) { this.p131 = p131; }
    
    public String getP141() { return p141; }
    public void setP141(String p141) { this.p141 = p141; }

    public String getRodzajFaktury() {
        return rodzajFaktury;
    }

    public void setRodzajFaktury(String rodzajFaktury) {
        this.rodzajFaktury = rodzajFaktury;
    }

    public List<FaWiersz> getFaWiersz() {
        return faWiersz;
    }

    public void setFaWiersz(List<FaWiersz> faWiersz) {
        this.faWiersz = faWiersz;
    }

    public Adnotacje getAdnotacje() {
        return adnotacje;
    }

    public void setAdnotacje(Adnotacje adnotacje) {
        this.adnotacje = adnotacje;
    }
}

