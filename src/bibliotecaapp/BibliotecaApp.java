package bibliotecaapp;


public class BibliotecaApp {

    public static void main(String[] args) {
        Biblioteca biblioteca=new Biblioteca();
        Libro libro1 = new Libro("It", "Stephen King", "978-0-670-81302-5");
        Libro libro2 = new Libro("Cien años de soledad", "Gabriel García Márquez", "978-0-06-088328-7");
        
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        
        Usuario usuario1=new Usuario("Lucas",1);
        Usuario usuario2=new Usuario("Martin",2);
        
        biblioteca.agregarUsuario(usuario1);
        biblioteca.agregarUsuario(usuario2);
        
        biblioteca.mostrarLibros();
        biblioteca.realizarPrestamo(libro2, usuario2, "06-21-26");
        biblioteca.mostrarLibros();
        biblioteca.realizarPrestamo(libro2, usuario1, "07-21-26");
        
        usuario2.mostrarLibrosPrestados();
        
    }
    
}
