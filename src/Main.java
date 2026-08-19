//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Material ej1=new Libro("001","La Iliada",1992,true,"No sé","12345");
        ej1.mostrarInfo();
        Material ej2=new Revista("002","Semana",2026,false,234,"Chisme");
        ej2.mostrarInfo();

        SistemaBiblioteca biblioteca = new SistemaBiblioteca();
        Libro libro1 = new Libro("BK-001", "Cien Años de Soledad", 1967,true, "Gabriel García Márquez", "978-0307474728");
        Libro libro2 = new Libro("BK-002", "El Principito", 1943,false, "Antoine de Saint-Exupéry", "978-0156013987");

        Revista revista1 = new Revista("RV-001", "National Geographic", 2024,true, 512, "Ciencia y Naturaleza");
        Revista revista2 = new Revista("RV-002", "Wired", 2023,true, 108, "Tecnología");

        biblioteca.registrarMaterial(libro1);
        biblioteca.registrarMaterial(libro2);
        biblioteca.registrarMaterial(revista1);
        biblioteca.registrarMaterial(revista2);

        System.out.println("---- CATALOGO COMPLETO ----");
        biblioteca.mostrarCatalogo();

        System.out.println("---- BUSCAR BK-001 ----");
        Material buscar = biblioteca.buscarMaterial("BK-001");
        if (buscar!=null){
                buscar.mostrarInfo();;
        } else {
            System.out.println("Material No Encontrado");
        }
        System.out.println("---- BUSCAR BK-999 ----");
        Material noBuscar = biblioteca.buscarMaterial("BK-999");
        if (noBuscar!=null){
                noBuscar.mostrarInfo();;
        } else {
            System.out.println("El Material No Existe");
        }

        biblioteca.agregarEspera("BK-002","Sebas Rincon");
        biblioteca.agregarEspera("BK-002","Silvana Rincon");
        biblioteca.agregarEspera("BK-002","Daniel Rincon");

        System.out.println("---- LISTA ESPERA ----");
        String primero = biblioteca.siguienteEnEspera("BK-002");
        System.out.println("Siguiente en espera (1º): " + primero);
        String segundo = biblioteca.siguienteEnEspera("BK-002");
        System.out.println("Siguiente en espera (2º): " + segundo);

        boolean reg1 = biblioteca.registrarMiembro("Sebas Rincon");
        boolean reg2 = biblioteca.registrarMiembro("Silvana Rincon");
        boolean reg4 = biblioteca.registrarMiembro("Sebas Rincon");
        boolean reg3 = biblioteca.registrarMiembro("Maria Celis");

        System.out.println("Registro 'Sebas Rincon': " + reg1);
        System.out.println("Registro 'Silvana Rincon': " + reg2);
        System.out.println("Registro 'Maria Celis': " + reg3);
        System.out.println("Registro 'Sebas Rincon': " + reg4);

        System.out.println("---- MEMBRESIAS ----");
        boolean tieneSebas = biblioteca.tieneMembresia("Sebas Rincon");
        System.out.println("¿'Sebas Rincon' tiene membresía?: " + tieneSebas); // true

        boolean tieneDaniel = biblioteca.tieneMembresia("Daniel Rincon");
        System.out.println("¿'Daniel Rincon' tiene membresía?: " + tieneDaniel);
    }
}