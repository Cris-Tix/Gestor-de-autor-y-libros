package com.mycompany.personaautor.logica;

import com.mycompany.personaautor.persistencia.ControladoraPersistencia;
import java.util.List;

public class Controladora {
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    //Metodo para guardar, llamado desde el boton guardar de CrearAutor
    public void guardar(String nombreAutor, String dniAutor, String pseudo, String libro) {
        Autor autor = new Autor();
        autor.nombre = nombreAutor;
        autor.setDni(Integer.parseInt(dniAutor));
        autor.pseudonimo = pseudo;
        autor.setLibro(libro);
        controlPersis.guardar(autor);
    }
    //Cuando llamamos a visualizar autores para la tabla de visualizaciones
    public List<Autor> traerAutor() {
        return controlPersis.traerAutores();
    }
    //En controladora, cuando se llama a eliminar autor, llama a ControladoraPersistencia
    public void borrarAutor(int num_cliente) {
        controlPersis.borrarAutor(num_cliente);
    }
    //en la Controladora, cuando se llama a modificar autor desde la clase ModificarAutor
    public void modificarAutor(Autor autor, String nombreAutor, String dniAutor, String pseudo, String libro) {
        autor.nombre = nombreAutor;
        autor.dni = Integer.parseInt(dniAutor);
        autor.pseudonimo = pseudo;
        autor.setLibro(libro);
        controlPersis.modificarAutor(autor);
    }
    //Trae el autor a editar en la pantalla de edicion
    public Autor traerAutor(int num_cliente) {
        return controlPersis.traerAutores(num_cliente);
    }            
}
