
public class Main {
    public static void main(String[] args) {

        //Juliana Castellanos Vanegas

        Ciclista c1 = new Ciclista("Egan", 29, 3, 45, 2);
        Boxeador b1 = new Boxeador("Yuberjen", 35, 1, 57, 2);
        Voleibolista v1 = new Voleibolista("Maria", 34, 3, 43, 19);

        System.out.println("Datos: ");
        System.out.println(c1.mostrarDatos());
        System.out.println(b1.mostrarDatos());
        System.out.println(v1.mostrarDatos());

        System.out.println("\nAtleta con mejor rendimiento: ");

        if (c1.calcularRendimiento() > b1.calcularRendimiento() && c1.calcularRendimiento() > v1.calcularRendimiento()) {
            System.out.println(c1.getNombre());
        } else if (b1.calcularRendimiento() > c1.calcularRendimiento() && b1.calcularRendimiento() > v1.calcularRendimiento()) {
            System.out.println(b1.getNombre());
        } else {
            System.out.println(v1.getNombre());
        }



    }
}