package com.example.wemauro.core.ports.in;

import java.util.Optional;
import java.util.UUID;

import com.example.wemauro.core.model.FileTransfer;

public interface GetArchivoCasoUso {
    /**
     * Recupera una transfereencia de archivos por su ID y valida su estado.
     * @param id
     * @return
     */
    Optional<FileTransfer> ejecutar(UUID id);
}
