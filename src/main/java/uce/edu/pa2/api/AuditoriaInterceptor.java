package uce.edu.pa2.api;


import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditoria
@Interceptor
public class AuditoriaInterceptor {

    @Inject
    private Instance<NotificacionAuditor> notificacion;

    @AroundInvoke
    public Object enviarAuditoria(InvocationContext context) throws Exception{
        Object resultado = context.proceed();
        System.out.println("Enviando notificaciones de la auditoria");
        
        for(NotificacionAuditor notificar: notificacion){
            System.out.print("> ");
            notificar.enviar();
        }
        return resultado;
    }

}
