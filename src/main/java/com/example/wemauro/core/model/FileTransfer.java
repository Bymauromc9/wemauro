package com.example.wemauro.core.model;

import java.rmi.server.UID;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import ch.qos.logback.classic.model.processor.LogbackClassicDefaultNestedComponentRules;

/* Clase modelo de la transferencia del archivo */
public class FileTransfer {

    private final UUID id; // Id unico interno y publico, esto evita tener los iDs secuenciales
    private final String nombreArchivo; // Nombre del archivo
    private final long tamanyoArchivo; // Tamaño en bytes del archivo
    private final String urlArchivo; // Url de descarga generado
    private final String emailEnvio; // Email de quien lo envia
    private final String emailRecibido; // Email de quien lo recibe
    private final String mensaje; // Mensaje opcional
    private final LocalDateTime fechaCreacion;
    private final LocalDateTime fechaExpiracion;
    private boolean estaExpirado;

    public FileTransfer(UUID id, String nombreArchivo, long tamanyoArchivo, String urlArchivo, String emailEnvio,
            String emailRecibido, String mensaje, LocalDateTime fechaCreacion, LocalDateTime fechaExpiracion,
            boolean estaExpirado) {
        this.id = id;
        this.nombreArchivo = nombreArchivo;
        this.tamanyoArchivo = tamanyoArchivo;
        this.urlArchivo = urlArchivo;
        this.emailEnvio = emailEnvio;
        this.emailRecibido = emailRecibido;
        this.mensaje = mensaje;
        this.fechaCreacion = fechaCreacion;
        this.fechaExpiracion = fechaExpiracion;
        this.estaExpirado = estaExpirado;
    }

    /**
     * Sirve para crear transferencias desde el caso de uso y centraliza la logica
     * de negico inicial, por ejemplo, los 7 dias de expiracion
     * 
     * @param nombreArchivo
     * @param tamanyoArchivo
     * @param urlArchivo
     * @param emailEnvio
     * @param emailRecibido
     * @param mensaje
     * @param fechaCreacion
     * @param fechaExpiracion
     * @param estaExpirado
     * @return
     */
    public static FileTransfer crearNuevo(String nombreArchivo, long tamanyoArchivo, String urlArchivo,
            String emailEnvio,
            String emailRecibido, String mensaje, LocalDateTime fechaCreacion, LocalDateTime fechaExpiracion,
            boolean estaExpirado) {
        LocalDateTime ahora = LocalDateTime.now();
        return new FileTransfer(UUID.randomUUID(),
                nombreArchivo,
                tamanyoArchivo,
                urlArchivo,
                emailEnvio,
                emailRecibido,
                mensaje,
                ahora,
                ahora.plusDays(7), // Fecha de expiracion de 7 dias
                false);
    }

    /**
     * Comprueba si ha expirado
     */
    public void validarExpiracion() {
        if (LocalDateTime.now().isAfter(this.fechaExpiracion))
            this.estaExpirado = true;
    }

    // Unicamente se usan GETTERS para mantener la inmutabilidad del objeto
    public UUID getId() {
        return id;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public long getTamanyoArchivo() {
        return tamanyoArchivo;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public String getEmailEnvio() {
        return emailEnvio;
    }

    public String getEmailRecibido() {
        return emailRecibido;
    }

    public String getMensaje() {
        return mensaje;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaExpiracion() {
        return fechaExpiracion;
    }

    public boolean estaExpirado() {
        return estaExpirado;
    }

}
