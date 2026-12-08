package com.example.demo;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.ws.CompteSoapService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CompteSoapServiceTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private CompteSoapService compteSoapService;

    @Test
    void shouldExposeWsdlAndPerformCrudOperations() {
        // 1. Verify WSDL endpoint is exposed by CXF
        ResponseEntity<String> wsdlResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/services/ws?wsdl", String.class);
        assertTrue(wsdlResponse.getStatusCode().is2xxSuccessful());
        assertNotNull(wsdlResponse.getBody());
        assertTrue(wsdlResponse.getBody().contains("BanqueWS"));

        // 2. Verify SOAP Service CRUD methods
        Compte created = compteSoapService.createCompte(3500.0, TypeCompte.EPARGNE);
        assertNotNull(created.getId());
        assertEquals(3500.0, created.getSolde());

        List<Compte> comptes = compteSoapService.getComptes();
        assertFalse(comptes.isEmpty());

        Compte fetched = compteSoapService.getCompteById(created.getId());
        assertNotNull(fetched);
        assertEquals(TypeCompte.EPARGNE, fetched.getType());

        assertTrue(compteSoapService.deleteCompte(created.getId()));
        assertNull(compteSoapService.getCompteById(created.getId()));
    }
}
