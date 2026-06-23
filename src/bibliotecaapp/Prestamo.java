package bibliotecaapp;

public class Prestamo {
private Libro libro;
private Usuario usuario;
private String fechaPrestamo;

    public Prestamo() {
    }

    public Prestamo(Libro libro, Usuario usuario, String fechaPrestamo) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = fechaPrestamo;
        
        libro.setDisponible(false);
        usuario.agregarLibrosPrestados(libro);
    }

    public Libro getLibro() {
        return libro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

public void mostrarInfo(){
    System.out.println("Prestamo: \"" + libro.getTitulo() + "\" prestado a " +
            usuario.getNombre() + " el " + fechaPrestamo);
}

}
