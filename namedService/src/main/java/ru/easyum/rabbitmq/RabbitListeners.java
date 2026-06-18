package ru.easyum.rabbitmq;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import ru.easyum.domain.Client;
import ru.easyum.service.NamedService;

@Component
public class RabbitListeners {

    private final NamedService namedService;

    public RabbitListeners(NamedService namedService) {
        this.namedService = namedService;
    }

    @RabbitListener(queues = "named-queue")
    public void newClientEventQueueListener(Client client){
        namedService.setNameAndSendNext(client);
    }

    @RabbitListener(queues = "approval-named-queue")
    public void afterApprovalClientEventQueueListener(Client client){
        namedService.getApprovalAndSendToMain(client);
    }
}
