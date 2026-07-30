package org.br.mineradora.message;

import jakarta.enterprise.context.ApplicationScoped;
import org.br.mineradora.dto.ProposalDTO;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ApplicationScoped
public class KafkaEvents {

    private final Logger logger = LoggerFactory.getLogger(KafkaEvents.class);

    @Channel("quotation-channel")
    Emitter<ProposalDTO> quotationRequestEmitter;

    public void sendNewKafkaEvent(ProposalDTO proposalDTO) {
        logger.info(" -- Enviando Proposal para Tópico Kafka --");
        quotationRequestEmitter.send(proposalDTO).toCompletableFuture().join();
    }

}
