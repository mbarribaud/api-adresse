package com.natsystem.api_tpbatch.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "adresse")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Adresse {

    @Id
    private String id;
    private String idFantoir;
    private Integer numero;
    private String rep;
    private String nomVoie;
    private String codePostal;
    private String codeInsee;
    private String nomCommune;
    private String codeInseeAncienneCommune;
    private String nomAncienneCommune;
    private Double x;
    private Double y;
    private Double lon;
    private Double lat;
    private String typePosition;
    private String alias;
    private String nomLd;
    private String libelleAcheminement;
    private String nomAfnor;
    private String sourcePosition;
    private String sourceNomVoie;
    private Integer certificationCommune;
    private String cadParcelles;

}
