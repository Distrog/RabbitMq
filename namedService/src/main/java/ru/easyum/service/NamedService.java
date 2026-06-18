package ru.easyum.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import ru.easyum.domain.Client;

@Service
@Slf4j
public class NamedService {

    private final RabbitTemplate rabbitTemplate;

    public NamedService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void setNameAndSendNext(Client client){
        client.setName(String.format("JavaClient_%d", client.getId()));
        rabbitTemplate.convertAndSend("clients.after.named", client);
        log.info("Клиенту установлено имя {}", client.getName());
    }

    public void getApprovalAndSendToMain(Client client){
        log.info("Клиенту установлено имя {} и статус {}", client.getName(), client.getVerificationStatus());
        rabbitTemplate.convertAndSend("clients.approvalNamed_result", client);
    }
}
