package com.melasoft.invoice.model;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TNaglowek")
public class Naglowek {

    @XmlElement(name = "KodFormularza", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private KodFormularza kodFormularza;

    @XmlElement(name = "WariantFormularza", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String wariantFormularza;

    @XmlElement(name = "DataWytworzeniaFa", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String dataWytworzeniaFa;

    @XmlElement(name = "SystemInfo", namespace = "http://crd.gov.pl/wzor/2023/06/29/12648/")
    private String systemInfo;

    public Naglowek() {
    }

    public KodFormularza getKodFormularza() {
        return kodFormularza;
    }

    public void setKodFormularza(KodFormularza kodFormularza) {
        this.kodFormularza = kodFormularza;
    }

    public String getWariantFormularza() {
        return wariantFormularza;
    }

    public void setWariantFormularza(String wariantFormularza) {
        this.wariantFormularza = wariantFormularza;
    }

    public String getDataWytworzeniaFa() {
        return dataWytworzeniaFa;
    }

    public void setDataWytworzeniaFa(String dataWytworzeniaFa) {
        this.dataWytworzeniaFa = dataWytworzeniaFa;
    }

    public String getSystemInfo() {
        return systemInfo;
    }

    public void setSystemInfo(String systemInfo) {
        this.systemInfo = systemInfo;
    }
}

