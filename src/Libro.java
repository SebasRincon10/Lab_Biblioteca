public class Libro extends Material{
    private String autor;
    private String isbn;

    public Libro(String codigoUnico, String titulo, int anioPublicacion, boolean esPrestable, String autor, String isbn) {
        super(codigoUnico, titulo, anioPublicacion, esPrestable);
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public String getTipo(){
        return "Libro";
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }
}
