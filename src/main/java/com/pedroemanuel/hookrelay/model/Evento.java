package com.pedroemanuel.hookrelay.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.Instant;

@Entity
@Table(name = "eventos")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;

    @Column(columnDefinition = "TEXT")
    private String payload;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private StatusEvento status;

    @Column(name = "criado_em")
    private Instant criadoEm;

    protected Evento() {}

    public Evento(String tipo, String payload) {
        this.tipo = tipo;
        this.payload = payload;
        this.status = StatusEvento.PENDENTE;
        this.criadoEm = Instant.now();
    }

    public Long getId() { return id; }
    public StatusEvento getStatus() { return status; }
}