package bibliotecaapp;

import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private int id;
    private ArrayList<Libro> librosPrestados;


    public Usuario(String nombre, int id) {
        this.nombre = nombre;
        this.id = id;
         this.librosPrestados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public ArrayList<Libro> getLibrosPrestados() {
        return librosPrestados;
    }
    
    public void agregarLibrosPrestados(Libro libro){
        librosPrestados.add(libro);
    }
    
    public void mostrarLibrosPrestados(){
 if(librosPrestados.isEmpty()){
        System.out.println(nombre + " no tiene libros prestados");
    } else {
        System.out.println("Libros prestados por " + nombre + ":");
        for(Libro libro : librosPrestados){
            System.out.println("- " + libro.getTitulo());
        }
    }
    }
}
