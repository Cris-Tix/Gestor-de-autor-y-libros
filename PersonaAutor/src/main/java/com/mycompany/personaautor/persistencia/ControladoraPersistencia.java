package com.mycompany.personaautor.persistencia;

import com.mycompany.personaautor.logica.Autor;
import com.mycompany.personaautor.persistencia.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladoraPersistencia {
    AutorJpaController autorJpa = new AutorJpaController();
    PersonaJpaController persoJpa = new PersonaJpaController();
    //Metodo para guardar en base de datos, usando create del JpaController
    public void guardar(Autor autor) {
        autorJpa.create(autor);
    }
    //Metodo para listar los autores llamado por la Controladora
    public List<Autor> traerAutores() {
        return autorJpa.findAutorEntities();
    }
    //Metodo para borrar autor llamado por la Controladora
    public void borrarAutor(int num_cliente) {
        try {
            autorJpa.destroy(num_cliente);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    //Metodo para la modificacion de autor llamado por Controladora
    public void modificarAutor(Autor autor) {
        try {
            autorJpa.edit(autor);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    //Metodo para traer autor llamado por la Controladora para la edicion
    public Autor traerAutores(int num_cliente) {
        return autorJpa.findAutor(num_cliente);
    }    
}
