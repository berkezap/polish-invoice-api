package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlRootElement(name = "Faktura", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
@XmlAccessorType(XmlAccessType.FIELD)
public class Faktura {

    @XmlElement(name = "Naglowek", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private Naglowek naglowek;

    @XmlElement(name = "Podmiot1", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private Podmiot1 podmiot1;

    @XmlElement(name = "Podmiot2", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private Podmiot2 podmiot2;

    @XmlElement(name = "Fa", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/", required = true)
    private Fa fa;

    public Faktura() {
    }

    public Naglowek getNaglowek() {
        return naglowek;
    }

    public void setNaglowek(Naglowek naglowek) {
        this.naglowek = naglowek;
    }

    public Podmiot1 getPodmiot1() {
        return podmiot1;
    }

    public void setPodmiot1(Podmiot1 podmiot1) {
        this.podmiot1 = podmiot1;
    }

    public Podmiot2 getPodmiot2() {
        return podmiot2;
    }

    public void setPodmiot2(Podmiot2 podmiot2) {
        this.podmiot2 = podmiot2;
    }

    public Fa getFa() {
        return fa;
    }

    public void setFa(Fa fa) {
        this.fa = fa;
    }
}

