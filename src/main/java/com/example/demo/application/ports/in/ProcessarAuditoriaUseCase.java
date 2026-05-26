package com.example.demo.application.ports.in;

import com.example.demo.infrastructure.adapters.in.messaging.dto.EventoDlqDTO;

public interface ProcessarAuditoriaUseCase {
    void executar(EventoDlqDTO evento);
}
