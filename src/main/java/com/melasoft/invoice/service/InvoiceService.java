package com.melasoft.invoice.service;

import com.melasoft.invoice.entity.InvoiceEntity;
import com.melasoft.invoice.exception.XmlValidationException;
import com.melasoft.invoice.model.Faktura;
import com.melasoft.invoice.repository.InvoiceRepository;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.StringReader;
import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class InvoiceService {

    private static final Logger logger = LoggerFactory.getLogger(InvoiceService.class);

    @Autowired
    private InvoiceRepository invoiceRepository;

    /**
     * Process Base64 encoded XML invoice and save to database
     * @param base64Xml Base64 encoded XML string
     * @return Saved InvoiceEntity
     * @throws Exception if validation or processing fails
     */
    @Transactional
    public InvoiceEntity processAndSaveInvoice(String base64Xml) throws Exception {
        logger.info("Starting invoice processing...");

        // Step 1: Base64 Decode
        String xmlString = decodeBase64(base64Xml);
        logger.debug("XML decoded successfully. Length: {}", xmlString.length());

        // Step 2: XSD Validation
        validateXml(xmlString);
        logger.info("XML validation successful");

        // Step 3: JAXB Unmarshal
        Faktura faktura = unmarshalXml(xmlString);
        logger.info("XML unmarshalled successfully");

        // Step 4: Data Extraction
        String nip = extractNip(faktura);
        String p1 = extractP1(faktura);
        String p2 = extractP2(faktura);

        logger.info("Extracted data - NIP: {}, P1: {}, P2: {}", nip, p1, p2);

        // Step 5: Save to Database
        InvoiceEntity entity = new InvoiceEntity(nip, p1, p2);
        InvoiceEntity savedEntity = invoiceRepository.save(entity);

        logger.info("Invoice saved successfully with ID: {}", savedEntity.getId());

        return savedEntity;
    }

    /**
     * Decode Base64 string to XML string
     */
    private String decodeBase64(String base64Xml) {
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(base64Xml.trim());
            return new String(decodedBytes, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException e) {
            logger.error("Base64 decoding failed", e);
            throw new XmlValidationException("Invalid Base64 encoding: " + e.getMessage());
        }
    }

    /**
     * Validate XML against XSD schema
     */
    private void validateXml(String xmlString) throws Exception {
        try {
            // Load XSD schema from classpath
            SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            var xsdUrl = getClass().getClassLoader().getResource("xsd/invoice.xsd");
            if (xsdUrl == null) {
                throw new XmlValidationException("invoice.xsd not found on classpath");
            }
            Schema schema = schemaFactory.newSchema(xsdUrl);
            Validator validator = schema.newValidator();
            validator.validate(new StreamSource(new StringReader(xmlString)));
            logger.debug("XML validation passed against XSD");
        } catch (Exception e) {
            logger.error("XML validation failed", e);
            throw new XmlValidationException("XML validation failed: " + e.getMessage(), e);
        }
    }

    /**
     * Unmarshal XML string to Faktura object
     */
    private Faktura unmarshalXml(String xmlString) throws JAXBException {
        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(Faktura.class);
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            
            StringReader reader = new StringReader(xmlString);
            Faktura faktura = (Faktura) unmarshaller.unmarshal(reader);
            
            return faktura;
        } catch (JAXBException e) {
            logger.error("XML unmarshalling failed", e);
            throw new XmlValidationException("Failed to parse XML: " + e.getMessage());
        }
    }

    /**
     * Extract NIP from Faktura object
     */
    private String extractNip(Faktura faktura) {
        if (faktura == null || faktura.getPodmiot1() == null || 
            faktura.getPodmiot1().getDaneIdentyfikacyjne() == null) {
            throw new XmlValidationException("Missing Podmiot1/DaneIdentyfikacyjne/NIP in XML");
        }
        
        String nip = faktura.getPodmiot1().getDaneIdentyfikacyjne().getNip();
        
        if (nip == null || nip.trim().isEmpty()) {
            throw new XmlValidationException("NIP value is empty");
        }
        
        return nip;
    }

    /**
     * Extract P_1 from Faktura object
     */
    private String extractP1(Faktura faktura) {
        if (faktura == null || faktura.getFa() == null) {
            throw new XmlValidationException("Missing Fa/P_1 in XML");
        }
        
        String p1 = faktura.getFa().getP1();
        
        if (p1 == null || p1.trim().isEmpty()) {
            throw new XmlValidationException("P_1 value is empty");
        }
        
        return p1;
    }

    /**
     * Extract P_2 from Faktura object
     */
    private String extractP2(Faktura faktura) {
        if (faktura == null || faktura.getFa() == null) {
            throw new XmlValidationException("Missing Fa/P_2 in XML");
        }
        
        String p2 = faktura.getFa().getP2();
        
        if (p2 == null || p2.trim().isEmpty()) {
            throw new XmlValidationException("P_2 value is empty");
        }
        
        return p2;
    }
}

