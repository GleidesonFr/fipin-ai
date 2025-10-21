package com.fipin.fipin_backend.models;

import java.time.Instant;
import java.util.UUID;

import com.fipin.fipin_backend.models.Enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = SigaaScrapingLogsModel.TABLE)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
public class SigaaScrapingLogsModel {
    public static final String TABLE = "sigaa_scraping_logs";

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "users_id")
    private UsersModel user;

    @Column(nullable = false)
    private Instant dateScraping;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;
}
