package org.sid.webclient.web;


import org.springframework.web.bind.annotation.*;
import service.EtudiantWebClient;

import java.util.Map;

@RestController
public class WebClientController {

    private final EtudiantWebClient svc;

    public WebClientController(EtudiantWebClient svc) {
        this.svc = svc;
    }

    @GetMapping("/all")
    public Map<String, Object> all() {
        return svc.getEtudiants();       // <-- nom correct
    }

    @DeleteMapping("/supp/{id}")
    public String supp(@PathVariable Long id) {
        return svc.deleteEtudiant(id);   // <-- nom correct
    }
}