package com.example.demo.application.ports.out;

import com.example.demo.core.domain.bo.AuditoriaBO;

public interface AuditoriaDatabasePort {
    void salvar(AuditoriaBO auditoria);
}