package bibliotecaapp;

import java.util.ArrayList;

public class Biblioteca {
private ArrayList<Libro> libros;
private ArrayList<Usuario> usuarios;
private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
   this.libros = new ArrayList<>();
   this.usuarios = new ArrayList<>();
    this.prestamos = new ArrayList<>();
    }


public void agregarLibro(Libro libro){
    libros.add(libro);
}

public void agregarUsuario(Usuario usuario){
    usuarios.add(usuario);
}

public Prestamo realizarPrestamo(Libro libro, Usuario usuario,String fecha){
     Prestamo prestamo = null;
    if(libro.isDisponible()){
        prestamo = new Prestamo(libro, usuario,fecha);
        prestamos.add(prestamo);
        System.out.println("----------------------------------------");
        System.out.println("Préstamo realizado con éxito");
        System.out.println("----------------------------------------");
    } else {
        System.out.println("----------------------------------------");
        System.out.println("El libro " + libro.getTitulo() + " no está disponible");
        System.out.println("----------------------------------------");
    }
    return prestamo;
    }

public void mostrarLibros(){
    System.out.println("----Lista de Libros----");
    for(Libro lib:libros){
        lib.mostrarInfo();
    }
}
    
public void realizarDevolucion(Prestamo prestamo, String fecha){
    Devolucion devolucion = new Devolucion(prestamo, fecha);
    System.out.println("----------------------------------------");
    devolucion.mostrarInfo();
    System.out.println("----------------------------------------");
}
}


