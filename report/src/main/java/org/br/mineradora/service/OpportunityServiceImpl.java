package org.br.mineradora.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.br.mineradora.dto.OpportunityDTO;
import org.br.mineradora.dto.ProposalDTO;
import org.br.mineradora.dto.QuotationDTO;
import org.br.mineradora.entity.OpportunityEntity;
import org.br.mineradora.entity.QuotationEntity;
import org.br.mineradora.repository.OpportunityRepository;
import org.br.mineradora.repository.QuotationRepository;
import org.br.mineradora.utils.CSVHelper;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@ApplicationScoped
public class OpportunityServiceImpl implements OpportunityService {

    @Inject
    QuotationRepository quotationRepository;

    @Inject
    OpportunityRepository opportunityRepository;


    @Override
    @Transactional
    public void buildOpportunity(ProposalDTO proposalDTO) {
        List<QuotationEntity> quotationEntities = quotationRepository.findAll().list();
        Collections.reverse(quotationEntities);

        OpportunityEntity opportunityEntity = new OpportunityEntity();
        opportunityEntity.setDate(new Date());
        opportunityEntity.setProposalId(proposalDTO.getProposalId());
        opportunityEntity.setCustomer(proposalDTO.getCustomer());
        opportunityEntity.setLastDollarQuotation(quotationEntities.get(0).getCurrencyPrice());
        opportunityEntity.setPriceTonne(proposalDTO.getPriceTonne());

        opportunityRepository.persist(opportunityEntity);
    }

    @Override
    @Transactional
    public void saveQuotation(QuotationDTO quotationDTO) {
        QuotationEntity quotationEntity = new QuotationEntity();
        quotationEntity.setDate(new Date());
        quotationEntity.setCurrencyPrice(quotationDTO.getCurrencyPrice());

        quotationRepository.persist(quotationEntity);
    }

    @Override
    public List<OpportunityDTO> generateOpportunities() {

        List<OpportunityDTO> opportunities = new ArrayList<>();
        opportunityRepository.findAll()
                .stream()
                .forEach(opportunity -> {
                    opportunities.add(OpportunityDTO.builder()
                            .proposalId(opportunity.getProposalId())
                            .customer(opportunity.getCustomer())
                            .priceTonne(opportunity.getPriceTonne())
                            .lastDollarQuotation(opportunity.getLastDollarQuotation())
                            .build());
                });
        return opportunities;
    }

    public ByteArrayInputStream generateCSVOpportunityReport() {
        List<OpportunityDTO> opportunities = generateOpportunities();

        opportunityRepository.findAll().list().forEach(opportunity -> {
            opportunities.add(OpportunityDTO.builder()
                    .proposalId(opportunity.getProposalId())
                    .customer(opportunity.getCustomer())
                    .priceTonne(opportunity.getPriceTonne())
                    .lastDollarQuotation(opportunity.getLastDollarQuotation())
                    .build());
        });

        return CSVHelper.OpportunityToCSV(opportunities);
    }
}
