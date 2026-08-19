public abstract class Material implements Catalogable{
    private String codigoUnico;
    private String titulo;
    private int anioPublicacion;
    private boolean esPrestable;

    public Material(String codigoUnico, String titulo, int anioPublicacion, boolean esPrestable) {
        this.codigoUnico = codigoUnico;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.esPrestable = esPrestable;
    }

    public abstract String getTipo();
    @Override
    public String getCodigoUnico() {
        return codigoUnico;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public boolean isEsPrestable() {
        return esPrestable;
    }

    public void mostrarInfo(){
        String estado= esPrestable ? "Disponible":"Prestado";
        System.out.println("["+getTipo()+"] "+titulo+" ("+anioPublicacion+") - "+estado);
    }

}
