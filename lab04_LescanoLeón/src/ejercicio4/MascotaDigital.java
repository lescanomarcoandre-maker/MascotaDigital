//Lescano Leon Marco Andre
package ejercicio4;
public class MascotaDigital {
    protected String nombre;
    protected int nivelFelicidad;
    protected int nivelEnergia;
    
    protected void jugar() {  
    }
    
    protected void comer() {
    }
    
    protected void dormir() {
    }
    
    protected void hacerSonido(){
    }

    public MascotaDigital() {
        nombre = null;
        nivelFelicidad=0;
        nivelEnergia=0;
    }

    public MascotaDigital(String nombre, int nivelFelicidad, int nivelEnergia) {
        this.setNombre(nombre);
        this.nivelFelicidad = nivelFelicidad;
        this.nivelEnergia = nivelEnergia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.isEmpty()) {
            System.out.println("El nombre de la mascota no puede estar vacío");
        } else {
        this.nombre = nombre;
        }
    }

    public int getNivelFelicidad() {
        return nivelFelicidad;
    }

    public void setNivelFelicidad(int nivelFelicidad) {
        if (nivelFelicidad<0 || nivelFelicidad>100) {
            System.out.println("Error, el nivel de felicidad no puede ser negativo");
        } else {
            this.nivelFelicidad = nivelFelicidad;
        }
    }

    public int getNivelEnergia() {
        return nivelEnergia;
    }

    public void setNivelEnergia(int nivelEnergia) {
        if (nivelEnergia<0 || nivelEnergia>100) {
            System.out.println("Error, el nivel de energia no puede ser negativo");
        } else {
            this.nivelEnergia = nivelEnergia;
        }
    }
    
    @Override
public String toString() {
    return "Mascota Digital{" + "Nombre de Pila: " + nombre + 
            ", " + " Nivel de Felicidad: " + nivelFelicidad + 
            " Nivel de Energía: " + nivelEnergia + "}";
}
    
}
