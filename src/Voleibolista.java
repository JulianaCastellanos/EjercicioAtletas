public class Voleibolista extends Atleta implements Evaluable{

    private int saquesEfectivos;
    private int bloqueos;

    public Voleibolista() {
    }

    public Voleibolista(String nombre, int edad, double horasEntrenamiento, int saquesEfectivos, int bloqueos) {
        super(nombre, edad, horasEntrenamiento);
        this.saquesEfectivos = saquesEfectivos;
        this.bloqueos = bloqueos;
    }

    public int getSaquesEfectivos() {
        return saquesEfectivos;
    }

    public void setSaquesEfectivos(int saquesEfectivos) {
        this.saquesEfectivos = saquesEfectivos;
    }

    public int getBloqueos() {
        return bloqueos;
    }

    public void setBloqueos(int bloqueos) {
        this.bloqueos = bloqueos;
    }

    @Override
    public String toString() {
        return "Voleibolista{" +
                "saquesEfectivos=" + saquesEfectivos +
                ", bloqueos=" + bloqueos +
                '}';
    }

    public String mostrarDatos () {
        return "\n----------------------------------------" +
                "\nDatos del atleta:" +
                "\n -Nombre: " + nombre +
                "\n -Edad: " + edad +
                "\nDatos de entrenamiento:" +
                "\n -Duración del entrenamiento: " + horasEntrenamiento +
                "\n -Saques Efectivos: " + saquesEfectivos +
                "\n -Bloqueos: " + bloqueos +
                "\nDesempeño:" +
                "\n -Nivel: " + clasificarNivel() +
                "\n -Bono: " + calcularBono() +
                "\n----------------------------------------";
    }

    @Override
    public double calcularRendimiento() {
        return (saquesEfectivos*2)+(bloqueos*3);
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
