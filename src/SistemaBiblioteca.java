import java.util.Map;
import java.util.HashMap;
public class SistemaBiblioteca {
    private Map<String,Material> catalogo=new HashMap<>();

    public void registrarMaterial(Material m){
        catalogo.put(m.getCodigoUnico(),m);
    }
    public Material buscarMaterial(String codigo){
        return catalogo.get(codigo);
    }
}
