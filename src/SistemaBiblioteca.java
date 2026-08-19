import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.HashSet;

public class SistemaBiblioteca {
    private Map<String, Material> catalogo = new HashMap<>();
    private Map<String,Queue<String>> listaEspera=new HashMap<>();
    private Set<String> miembros = new HashSet<>();
    public void registrarMaterial(Material m) {
        catalogo.put(m.getCodigoUnico(), m);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo);
    }

    public void mostrarCatalogo() {
        for (Map.Entry<String, Material> entry : catalogo.entrySet()) {
            entry.getValue().mostrarInfo();
        }
    }
     public void agregarEspera(String codigoMaterial,String usuario){
         if (!listaEspera.containsKey(codigoMaterial)) {
             listaEspera.put(codigoMaterial, new ArrayDeque<>());
         }
         listaEspera.get(codigoMaterial).add(usuario);
     }
    public String siguienteEnEspera(String codigoMaterial) {
        Queue<String> cola = listaEspera.get(codigoMaterial);
        if (cola != null) {
            return cola.poll();
        }
        return null;
    }
    public boolean registrarMiembro(String usuario) {
        boolean fueAgregado = miembros.add(usuario);

        if (!fueAgregado) {
            System.out.println("El usuario '" + usuario + "' ya tiene membresía activa.");
        } else {
            System.out.println("Usuario '" + usuario + "' registrado correctamente.");
        }

        return fueAgregado;
    }

    public boolean tieneMembresia(String usuario) {
        return miembros.contains(usuario);
    }
}
