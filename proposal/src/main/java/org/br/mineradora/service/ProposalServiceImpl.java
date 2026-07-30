package org.br.mineradora.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.br.mineradora.dto.ProposalDTO;
import org.br.mineradora.dto.ProposalDetailsDTO;
import org.br.mineradora.entity.ProposalEntity;
import org.br.mineradora.message.KafkaEvents;
import org.br.mineradora.repository.ProposalRepository;

import java.util.Date;

@ApplicationScoped
public class ProposalServiceImpl implements ProposalService {

    @Inject
    ProposalRepository proposalRepository;

    @Inject
    KafkaEvents kafkaEvents;


    @Override
    public ProposalDetailsDTO findFullProposalDetails(long id) {
        ProposalEntity proposal = proposalRepository.findById(id);

        return ProposalDetailsDTO.builder()
                .proposalId(proposal.getId())
                .country(proposal.getContry())
                .customer(proposal.getCustommer())
                .priceTonne(proposal.getPriceTonne())
                .proposalValidityDays(proposal.getProposalValidityDays())
                .tonnes(proposal.getTonnes())
                .build();
    }

    @Override
    @Transactional
    public void createProposal(ProposalDetailsDTO proposalDetailsDTO) {
        ProposalDTO proposalDTO = buildAndSaveNewProposal(proposalDetailsDTO);
        kafkaEvents.sendNewKafkaEvent(proposalDTO);
    }

    private ProposalDTO buildAndSaveNewProposal(ProposalDetailsDTO proposalDetailsDTO) {
        try {

            ProposalEntity proposalEntity = new ProposalEntity();

            proposalEntity.setCreated(new Date());
            proposalEntity.setContry(proposalDetailsDTO.getCountry());
            proposalEntity.setPriceTonne(proposalDetailsDTO.getPriceTonne());
            proposalEntity.setProposalValidityDays(proposalDetailsDTO.getProposalValidityDays());
            proposalEntity.setTonnes(proposalDetailsDTO.getTonnes());
            proposalEntity.setCustommer(proposalDetailsDTO.getCustomer());

            proposalRepository.persist(proposalEntity);

            return ProposalDTO.builder()
                    .proposalId(proposalEntity.getId())
                    .priceTonne(proposalEntity.getPriceTonne())
                    .customer(proposalEntity.getCustommer())
                    .build();

        } catch (Exception e) {
            throw new  RuntimeException(e);
        }
    }

    @Override
    public void removeProposal(long id) {
        proposalRepository.deleteById(id);
    }
}
