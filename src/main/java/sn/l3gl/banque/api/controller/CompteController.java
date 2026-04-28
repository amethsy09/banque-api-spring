package sn.l3gl.banque.api.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.l3gl.banque.api.dto.CreateCompteRequest;

import java.net.URI;
@RequestMapping("/api/comptes")
@RestController
public class CompteController {

    @PostMapping
    public ResponseEntity<Void> saveCompte(@Valid @RequestBody CreateCompteRequest compte) {

        URI uri = URI.create("/api/comptes/1");
        return ResponseEntity.created(uri).build();
    }
}
