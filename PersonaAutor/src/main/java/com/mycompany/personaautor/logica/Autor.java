package com.mycompany.personaautor.logica;
import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
@Entity
@PrimaryKeyJoinColumn(name = "idPersona")
public class Autor extends Persona implements Serializable {
   
    public String pseudonimo;
    private String libro;

    public String getLibro() {
        return libro;
    }
    public void setLibro(String libro) {
        this.libro = libro;
    }
    public Autor() {
    }
    public Autor(String pseudonimo, int dni, String nombre) {
        super(dni, nombre);
        this.pseudonimo = pseudonimo;    
    }
    public int getDni() {
        return dni;
    }
    public void setDni(int dni) {
        this.dni = dni;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    } 
}
