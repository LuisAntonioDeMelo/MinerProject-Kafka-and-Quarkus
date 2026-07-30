package org.br.mineradora.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.br.mineradora.dto.ProposalDetailsDTO;
@ApplicationScoped
public interface ProposalService {

    ProposalDetailsDTO findFullProposalDetails(long id);

    void createProposal(ProposalDetailsDTO proposalDetailsDTO);

    void removeProposal(long id);
}
