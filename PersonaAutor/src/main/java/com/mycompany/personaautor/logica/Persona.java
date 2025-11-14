package com.mycompany.personaautor.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
@Inheritance(strategy=InheritanceType.JOINED)
@Entity
public class Persona implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE) 
    private int idPersona;
    public int dni;
    public String nombre;

    public Persona() {
    }
    public Persona(int dni, String nombre) {    
        this.dni = dni;
        this.nombre = nombre;
    }
    public int getIdPersona() {
        return idPersona;
    }
    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    } 
}
