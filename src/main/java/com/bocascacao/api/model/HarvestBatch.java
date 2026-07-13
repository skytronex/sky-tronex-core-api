package com.bocascacao.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "harvest_batches", schema = "eudr_bocas")
public class HarvestBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "local_offline_id", nullable = false, unique = true)
    private String localOfflineId;

    @Column(name = "field_agent_id")
    private UUID fieldAgentId;

    @Column(name = "harvest_weight", nullable = false)
    private BigDecimal harvestWeight;

    @Column(name = "moisture_content", nullable = false)
    private BigDecimal moistureContent;

    @Column(name = "sync_status")
    private String syncStatus = "synced";

    @Column(name = "recorded_at", nullable = false)
    private ZonedDateTime recordedAt;

    @Column(name = "synced_at")
    private ZonedDateTime syncedAt;

    // --- FULL GETTERS AND SETTERS ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getLocalOfflineId() { return localOfflineId; }
    public void setLocalOfflineId(String localOfflineId) { this.localOfflineId = localOfflineId; }

    public UUID getFieldAgentId() { return fieldAgentId; }
    public void setFieldAgentId(UUID fieldAgentId) { this.fieldAgentId = fieldAgentId; }

    public BigDecimal getHarvestWeight() { return harvestWeight; }
    public void setHarvestWeight(BigDecimal harvestWeight) { this.harvestWeight = harvestWeight; }

    public BigDecimal getMoistureContent() { return moistureContent; }
    public void setMoistureContent(BigDecimal moistureContent) { this.moistureContent = moistureContent; }

    public String getSyncStatus() { return syncStatus; }
    public void setSyncStatus(String syncStatus) { this.syncStatus = syncStatus; }

    public ZonedDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(ZonedDateTime recordedAt) { this.recordedAt = recordedAt; }

    public ZonedDateTime getSyncedAt() { return syncedAt; }
    public void setSyncedAt(ZonedDateTime syncedAt) { this.syncedAt = syncedAt; }
}
