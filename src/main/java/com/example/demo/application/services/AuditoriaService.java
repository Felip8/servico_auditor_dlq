package com.example.demo.application.services;

import com.example.demo.application.ports.out.AuditoriaDatabasePort;
import com.example.demo.core.domain.bo.AuditoriaBO;
import com.example.demo.core.domain.bo.ItemBO;
import com.example.demo.infrastructure.adapters.in.messaging.dto.EventoDlqDTO;
import com.example.demo.infrastructure.adapters.in.messaging.dto.ItemEventoDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AuditoriaService {

    private final AuditoriaDatabasePort databasePort;

    public AuditoriaService(AuditoriaDatabasePort databasePort) {
        this.databasePort = databasePort;
    }

    public void executar(EventoDlqDTO evento) {
        System.out.println("Iniciando processamento no Core de Negócio...");

        List<ItemBO> itensBO = new ArrayList<>();
        if (evento.getOrderItems() != null) {
            for (ItemEventoDTO itemDTO : evento.getOrderItems()) {
                itensBO.add(new ItemBO(itemDTO.getSku(), itemDTO.getAmount()));
            }
        }

        String payloadString = "Cliente: " + evento.getCustomerId() + " | Origem: " + evento.getOrigin();

        String errorId = UUID.randomUUID().toString();
        String queueName = evento.getOrigin();
        LocalDateTime timestamp = LocalDateTime.now();
        String status = "PENDING_ANALYSIS";

        String severity = (itensBO.size() > 3) ? "HIGH" : "MEDIUM";

        AuditoriaBO auditoria = new AuditoriaBO(
                errorId,
                queueName,
                payloadString,
                timestamp,
                status,
                severity,
                itensBO);

        System.out.println("Triagem concluída com sucesso!");
        System.out.println("ID do Erro Gerado: " + auditoria.getErrorId());
        System.out.println("Severidade Calculada: " + auditoria.getSeverity());

        // 4. Manda salvar no banco de dados H2
        databasePort.salvar(auditoria);
    }
}