package uce.edu.pa2.api;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class AuditarEmail implements NotificacionAuditor {

    @Override
    public void enviar() {
        System.out.println("Enviando auditoria por Email");
    }

}
