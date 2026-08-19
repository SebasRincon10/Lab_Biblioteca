//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Material ej1=new Libro("001","La Iliada",1992,true,"No sé","12345");
        ej1.mostrarInfo();
        Material ej2=new Revista("002","Semana",2026,false,234,"Chisme");
        ej2.mostrarInfo();
    }
}