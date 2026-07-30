package org.br.mineradora.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Table(name = "proposal")
@Data
@Entity
public class ProposalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String custommer;

    @Column(name = "price_tonne")
    private BigDecimal priceTonne;

    private String contry;

    @Column(name = "proposal_validity_days")
    private Integer proposalValidityDays;

    private Integer tonnes;

    private Date created;
}
