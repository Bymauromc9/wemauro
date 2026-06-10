package com.example.wemauro.core.ports.in;

import java.io.InputStream;

import com.example.wemauro.core.model.FileTransfer;

public interface SubidaArchivoCasoUso {
    /**
     * Se ejecuta para subir un archivo y crear una transferencia
     * 
     * @param streamArchivo
     * @param nombreArchivo
     * @param tamanyoArchivo
     * @param emailEnvio
     * @param emailRecibido
     * @param mensaje
     * @return
     */
    FileTransfer ejecutar(
            InputStream streamArchivo,
            String nombreArchivo,
            long tamanyoArchivo,
            String emailEnvio,
            String emailRecibido,
            String mensaje);
}
