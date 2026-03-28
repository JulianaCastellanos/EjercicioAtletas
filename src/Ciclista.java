public class Ciclista extends Atleta implements Evaluable {

    private double kilometrosRecorridos;
    private double tiempoHoras;

    public Ciclista() {
    }

    public Ciclista(String nombre, int edad, double horasEntrenamiento, double kilometrosRecorridos, double tiempoHoras) {
        super(nombre, edad, horasEntrenamiento);
        this.kilometrosRecorridos = kilometrosRecorridos;
        this.tiempoHoras = tiempoHoras;
    }

    public double getKilometrosRecorridos() {
        return kilometrosRecorridos;
    }

    public void setKilometrosRecorridos(double kilometrosRecorridos) {
        this.kilometrosRecorridos = kilometrosRecorridos;
    }

    public double getTiempoHoras() {
        return tiempoHoras;
    }

    public void setTiempoHoras(double tiempoHoras) {
        this.tiempoHoras = tiempoHoras;
    }

    @Override
    public String toString() {
        return "Ciclista{" +
                "kilometrosRecorridos=" + kilometrosRecorridos +
                ", tiempoHoras=" + tiempoHoras +
                '}';
    }

    public String mostrarDatos () {
        return "\n----------------------------------------" +
                "\nDatos del atleta:" +
                "\n -Nombre: " + nombre +
                "\n -Edad: " + edad +
                "\nDatos de entrenamiento:" +
                "\n -Kilometros recorridos: " + kilometrosRecorridos +
                "\n -Tiempo (en horas): " + tiempoHoras +
                "\nDesempeño:" +
                "\n -Nivel: " + clasificarNivel() +
                "\n -Bono: " + calcularBono() +
                "\n----------------------------------------";
    }

    @Override
    public double calcularRendimiento () {
        return kilometrosRecorridos / tiempoHoras;
    }

    @Override
    public String clasificarNivel () {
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
