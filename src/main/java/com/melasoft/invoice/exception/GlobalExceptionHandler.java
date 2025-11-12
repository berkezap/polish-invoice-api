package com.melasoft.invoice.exception;

import com.melasoft.invoice.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.xml.bind.JAXBException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.xml.sax.SAXException;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Handle XML validation errors
     */
    @ExceptionHandler(XmlValidationException.class)
    public ResponseEntity<ErrorResponse> handleXmlValidationException(
            XmlValidationException ex, 
            HttpServletRequest request) {
        
        logger.error("XML validation error: {}", ex.getMessage());
        
        ErrorResponse error = new ErrorResponse(
            "XML Validation Error",
            ex.getMessage(),
            request.getRequestURI()
        );
        
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(error);
    }

    /**
     * Handle SAX (XML parsing) errors
     */
    @ExceptionHandler(SAXException.class)
    public ResponseEntity<ErrorResponse> handleSAXException(
            SAXException ex, 
            HttpServletRequest request) {
        
        logger.error("XML parsing error: {}", ex.getMessage());
        
        ErrorResponse error = new ErrorResponse(
            "XML Parsing Error",
            "Invalid XML structure: " + ex.getMessage(),
            request.getRequestURI()
        );
        
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(error);
    }

    /**
     * Handle JAXB (XML binding) errors
     */
    @ExceptionHandler(JAXBException.class)
    public ResponseEntity<ErrorResponse> handleJAXBException(
            JAXBException ex, 
            HttpServletRequest request) {
        
        logger.error("JAXB error: {}", ex.getMessage());
        
        ErrorResponse error = new ErrorResponse(
            "XML Processing Error",
            "Failed to process XML: " + ex.getMessage(),
            request.getRequestURI()
        );
        
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(error);
    }

    /**
     * Handle validation errors (e.g., missing required fields)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {
        
        String errorMessage = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(FieldError::getDefaultMessage)
            .collect(Collectors.joining(", "));
        
        logger.error("Validation error: {}", errorMessage);
        
        ErrorResponse error = new ErrorResponse(
            "Validation Error",
            errorMessage,
            request.getRequestURI()
        );
        
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(error);
    }

    /**
     * Handle illegal argument exceptions (e.g., Base64 decode errors)
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
            IllegalArgumentException ex,
            HttpServletRequest request) {
        
        logger.error("Illegal argument: {}", ex.getMessage());
        
        ErrorResponse error = new ErrorResponse(
            "Invalid Input",
            ex.getMessage(),
            request.getRequestURI()
        );
        
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(error);
    }

    /**
     * Handle all other unexpected errors
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex, 
            HttpServletRequest request) {
        
        logger.error("Unexpected error", ex);
        
        ErrorResponse error = new ErrorResponse(
            "Internal Server Error",
            "An unexpected error occurred: " + ex.getMessage(),
            request.getRequestURI()
        );
        
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(error);
    }
}

