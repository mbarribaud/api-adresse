package com.natsystem.api_tpbatch.Services;

import com.natsystem.api_tpbatch.Entity.Adresse;
import com.natsystem.api_tpbatch.Repo.AdresseRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdresseServices {
    private final AdresseRepo adresseBddRepo;

    @Transactional(readOnly = true)
    public List<Adresse> findByCodePostal(String codePostal) {
        return adresseBddRepo.findByCodePostal(codePostal);
    }
}
