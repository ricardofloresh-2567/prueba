package com.iestp.sistemaveterinaria.modelo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "mascota_id", nullable = false)
    private Mascota mascota;

    @ManyToOne
    @JoinColumn(name = "veterinario_id", nullable = false)
    private Veterinario veterinario;

    @Column(nullable = false)
    private String fecha;

    @Column(nullable = false)
    private String motivo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoCita estado = EstadoCita.Programada; // Valor por defecto

    public Cita() { }

    public Cita(Mascota mascota, Veterinario veterinario, String fecha, String motivo, EstadoCita estado) {
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.fecha = fecha;
        this.motivo = motivo;
        this.estado = (estado != null) ? estado : EstadoCita.Programada;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }

    // Permite recibir {"mascota_id": 1} del frontend en lugar de {"mascota": {"id": 1}}
    @JsonProperty("mascota_id")
    public void setMascotaId(Long mascotaId) {
        this.mascota = new Mascota();
        this.mascota.setId(mascotaId);
    }

    public Veterinario getVeterinario() { return veterinario; }
    public void setVeterinario(Veterinario veterinario) { this.veterinario = veterinario; }

    // Permite recibir {"veterinario_id": 1} del frontend
    @JsonProperty("veterinario_id")
    public void setVeterinarioId(Long veterinarioId) {
        this.veterinario = new Veterinario();
        this.veterinario.setId(veterinarioId);
    }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }
}