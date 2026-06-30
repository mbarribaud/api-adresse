package com.natsystem.api_tpbatch.Controller;

import com.natsystem.api_tpbatch.Entity.Adresse;
import com.natsystem.api_tpbatch.Services.AdresseServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/adresse")
@RequiredArgsConstructor
public class AdresseController {
    private final AdresseServices adresseServices;

    @GetMapping("/{CodePostal}")
    public List<Adresse> findByCodePostal(@RequestParam String codePostal) {
        return adresseServices.findByCodePostal(codePostal);
    }
}
