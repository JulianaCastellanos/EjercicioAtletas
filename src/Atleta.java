public abstract class Atleta {

    protected String nombre;
    protected int edad;
    protected double horasEntrenamiento;

    public Atleta() {
    }

    public Atleta(String nombre, int edad, double horasEntrenamiento) {
        this.nombre = nombre;
        this.edad = edad;
        this.horasEntrenamiento = horasEntrenamiento;
    }

    public String getNombre() {
        return nombre;
    }

    //Métodos

    public String mostrarDatos () {
        return "\n----------------------------------------" +
                "\nDatos del atleta:" +
                "\n -Nombre: " + nombre +
                "\n -Edad: " + edad +
                "\nDatos de entrenamiento: " +
                "\n -Duración del entrenamiento: " + horasEntrenamiento +
                "\n----------------------------------------";
    }

    public abstract double calcularRendimiento ();

}
