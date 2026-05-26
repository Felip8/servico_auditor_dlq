package com.example.demo.infrastructure.adapters.out.database;

import com.example.demo.application.ports.out.AuditoriaDatabasePort;
import com.example.demo.core.domain.bo.AuditoriaBO;
import com.example.demo.infrastructure.adapters.out.database.entity.AuditoriaEntity;
import com.example.demo.infrastructure.adapters.out.database.repository.AuditoriaJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class AuditoriaDatabaseAdapter implements AuditoriaDatabasePort {

    private final AuditoriaJpaRepository repository;

    public AuditoriaDatabaseAdapter(AuditoriaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void salvar(AuditoriaBO auditoria) {
        AuditoriaEntity entity = new AuditoriaEntity();
        entity.setErrorId(auditoria.getErrorId());
        entity.setQueueName(auditoria.getQueueName());
        entity.setPayload(auditoria.getPayload());
        entity.setTimestamp(auditoria.getTimestamp());
        entity.setStatus(auditoria.getStatus());
        entity.setSeverity(auditoria.getSeverity());

        repository.save(entity);
        System.out.println(">> [BANCO DE DADOS] Registro de auditoria salvo com sucesso no H2!");
    }
}