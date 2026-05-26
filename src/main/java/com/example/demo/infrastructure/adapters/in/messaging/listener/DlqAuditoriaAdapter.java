package com.example.demo.infrastructure.adapters.in.messaging.listener;

import org.springframework.stereotype.Component;
import com.example.demo.application.services.AuditoriaService;
import com.example.demo.infrastructure.adapters.in.messaging.dto.EventoDlqDTO;
import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class DlqAuditoriaAdapter {

    private final AuditoriaService auditoriaService;

    public DlqAuditoriaAdapter(AuditoriaService auditoriaService) {
        this.auditoriaService = auditoriaService;
    }

    @SqsListener("${queue.order-events}")
    public void listen(EventoDlqDTO evento) {
        System.out.println(">> [SQS] Mensagem recebida na DLQ para o cliente: " + evento.getCustomerId());

        auditoriaService.executar(evento);

        System.out.println("Mensagem da DLQ processada e enviada para triagem com sucesso.");
    }
}