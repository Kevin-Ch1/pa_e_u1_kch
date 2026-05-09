package uce.edu.pa2.api;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class AuditarSMS implements NotificacionAuditor{

    @Override
    public void enviar() {
        System.out.println("Enviando auditoria por SMS");
    }
}
