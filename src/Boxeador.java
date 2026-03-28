public class Boxeador extends Atleta implements Evaluable{

    private int golpesAcertados;
    private int peleasGanadas;

    public Boxeador() {
    }

    public Boxeador(String nombre, int edad, double horasEntrenamiento, int golpesAcertados, int peleasGanadas) {
        super(nombre, edad, horasEntrenamiento);
        this.golpesAcertados = golpesAcertados;
        this.peleasGanadas = peleasGanadas;
    }

    public int getGolpesAcertados() {
        return golpesAcertados;
    }

    public void setGolpesAcertados(int golpesAcertados) {
        this.golpesAcertados = golpesAcertados;
    }

    public int getPeleasGanadas() {
        return peleasGanadas;
    }

    public void setPeleasGanadas(int peleasGanadas) {
        this.peleasGanadas = peleasGanadas;
    }

    @Override
    public String toString() {
        return "Boxeador{" +
                "golpesAcertados=" + golpesAcertados +
                ", peleasGanadas=" + peleasGanadas +
                '}';
    }

    public String mostrarDatos () {
        return "\n----------------------------------------" +
                "\nDatos del atleta:" +
                "\n -Nombre: " + nombre +
                "\n -Edad: " + edad +
                "\nDatos de entrenamiento:" +
                "\n -Duración del entrenamiento: " + horasEntrenamiento +
                "\n -Peleas Ganadas: " + peleasGanadas +
                "\n -Golpes Acertados: " + golpesAcertados +
                "\nDesempeño:" +
                "\n -Nivel: " + clasificarNivel() +
                "\n -Bono: " + calcularBono() +
                "\n----------------------------------------";
    }

    @Override
    public double calcularRendimiento() {
        return (golpesAcertados*0.5)+(peleasGanadas*10);
    }

    @Override
    public String clasificarNivel() {
        if (calcularRendimiento() < 30){
            return "Básico";
        } else if (calcularRendimiento() >= 30 && calcularRendimiento() < 70){
            return "Competente";
        } else {
            return "Elite";
        }
    }

    @Override
    public int calcularBono() {
        if (clasificarNivel().equals("Básico")) {
            return 50000;
        } else if (clasificarNivel().equals("Competente")) {
            return 150000;
        } else if (clasificarNivel().equals("Elite")) {
            return 300000;
        }
        return 0;
    }


}
