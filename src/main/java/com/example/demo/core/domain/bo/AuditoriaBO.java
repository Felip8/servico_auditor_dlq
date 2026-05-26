package com.example.demo.core.domain.bo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class AuditoriaBO {
    private String errorId;
    private String queueName;
    private String payload;
    private LocalDateTime timestamp;
    private String status;
    private String severity;
    private List<ItemBO> itens;

    public AuditoriaBO() {}

    public AuditoriaBO(String errorId, String queueName, String payload, LocalDateTime timestamp, String status, String severity, List<ItemBO> itens) {
        this.errorId = errorId != null ? errorId : UUID.randomUUID().toString();
        this.queueName = queueName;
        this.payload = payload;
        this.timestamp = timestamp != null ? timestamp : LocalDateTime.now();
        this.status = status != null ? status : "PENDING_ANALYSIS";
        this.severity = severity;
        this.itens = itens;
    }

    public String getErrorId() { return errorId; }
    public void setErrorId(String errorId) { this.errorId = errorId; }

    public String getQueueName() { return queueName; }
    public void setQueueName(String queueName) { this.queueName = queueName; }

    public String getPayload() { return payload; }
    public void setPayload(String payload) { this.payload = payload; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public List<ItemBO> getItens() { return itens; }
    public void setItens(List<ItemBO> itens) { this.itens = itens; }
}