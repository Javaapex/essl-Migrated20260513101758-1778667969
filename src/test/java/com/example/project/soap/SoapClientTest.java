```java
package com.example.project.soap;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@ExtendWith({MockitoExtension.class, SpringExtension.class})
public class SoapClientTest {

    private SoapClient soapClient = new SoapClient();

    @Test
    public void testCallSoap_ValidInput_ReturnsSOAPMessage() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage soapMessage = soapClient.callSoap(fromDate, toDate);

        // Assert
        assertNotNull(soapMessage);
    }

    @Test
    public void testCallSoap_NullFromDate_ThrowsException() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoap_EmptyFromDate_ThrowsException() {
        // Arrange
        String fromDate = "";
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoap_ValidInput_ReturnsSOAPMessageWithExpectedNamespace() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage soapMessage = soapClient.callSoap(fromDate, toDate);

        // Assert
        SOAPPart soapPart = soapMessage.getSOAPPart();
        SOAPEnvelope envelope = soapPart.getEnvelope();
        assertEquals("http://tempuri.org/", envelope.getNamespaceURI());
    }

    @Test
    public void testBuildRequest_ValidInput_ReturnsSOAPMessage() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage soapMessage = soapClient.buildRequest(fromDate, toDate);

        // Assert
        assertNotNull(soapMessage);
    }

    @Test
    public void testBuildRequest_NullFrom_ThrowsException() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequest_EmptyFrom_ThrowsException() {
        // Arrange
        String fromDate = "";
        String toDate = "2022-01-31";

        // Act and Assert
        Assertions.assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequest_ValidInput_ReturnsSOAPMessageWithExpectedNamespace() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage soapMessage = soapClient.buildRequest(fromDate, toDate);

        // Assert
        SOAPPart soapPart = soapMessage.getSOAPPart();
        SOAPEnvelope envelope = soapPart.getEnvelope();
        assertEquals("http://tempuri.org/", envelope.getNamespaceURI());
    }

    @Test
    public void testBuildRequest_ValidInput_ReturnsSOAPMessageWithExpectedBody() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage soapMessage = soapClient.buildRequest(fromDate, toDate);

        // Assert
        SOAPBody body = soapMessage.getSOAPBody();
        SOAPElement method = body.getChildElements().next();
        assertEquals("GetTransactionsLog", method.getLocalName());
        assertEquals("tem", method.getNamespaceURI());
    }
}
```