package uce.edu.pa2.api;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RegistrarService {

    @Auditoria
    public void registrarEvento(Usuario usuario, Evento evento){
        System.out.println("Registrando al usuario " + usuario.getNombre() + " con correo: " + usuario.getCorreo());
        System.out.println("Con el evento: " + evento.getTipoEvento());
        
    }
}
