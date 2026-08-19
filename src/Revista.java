public class Revista extends Material{
    private int edicion;
    private String tematica;

    public Revista(String codigoUnico, String titulo, int anioPublicacion, boolean esPrestable, int edicion, String tematica) {
        super(codigoUnico, titulo, anioPublicacion, esPrestable);
        this.edicion = edicion;
        this.tematica = tematica;
    }

    @Override
    public String getTipo() {
        return "Revista";
    }

    public String getTematica() {
        return tematica;
    }

    public int getEdicion() {
        return edicion;
    }
}
