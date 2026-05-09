package uce.edu.pa2.api;

public class Usuario {

    private String nombre;
    private String correo;

    public Usuario(){}

    public Usuario(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setApellido(String correo) {
        this.correo = correo;
    }
    

}
