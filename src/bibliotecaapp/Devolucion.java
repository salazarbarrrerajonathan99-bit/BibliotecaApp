package bibliotecaapp;

public class Devolucion {
    private Prestamo prestamo;
    private String fechaDevolucion;

    public Devolucion(Prestamo prestamo, String fechaDevolucion) {
        this.prestamo = prestamo;
        this.fechaDevolucion = fechaDevolucion;
        
        prestamo.getLibro().setDisponible(true);
        prestamo.getUsuario().getLibrosPrestados().remove(prestamo.getLibro());
    }

    public Prestamo getPrestamo() {
        return prestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }
    
    public void mostrarInfo( ){
        System.out.println("\""+prestamo.getLibro().getTitulo()+"\" devuelto por "+
                prestamo.getUsuario().getNombre()+" el "+fechaDevolucion);
    }
    
}
