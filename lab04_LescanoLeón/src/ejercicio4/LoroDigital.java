//Lescano Leon Marco Andre
package ejercicio4;
public class LoroDigital extends MascotaDigital{
    
    private String raza;
    private String tamaño;
    private String color;
    
    private void Volar(){
        nivelEnergia = nivelEnergia - 15;
    nivelFelicidad = nivelFelicidad + 10;
    if (nivelEnergia < 0) {nivelEnergia = 0;}
    if (nivelFelicidad > 100) {nivelFelicidad = 100;}
    System.out.println(nombre + " esta volando.");
    }
    
    public void cantar() {
    nivelEnergia = nivelEnergia - 5;
    nivelFelicidad = nivelFelicidad + 10;
    if (nivelEnergia < 0) {nivelEnergia = 0;}
    if (nivelFelicidad > 100) {nivelFelicidad = 100;}
    System.out.println(nombre + " está cantando una melodía alegre.");
}

    public LoroDigital() {
        raza = null;
        tamaño = null;
        color = null;
    }

    public LoroDigital(String raza,String tamaño, String color, String nombre, int nivelFelicidad, int nivelEnergia) {
        super(nombre, nivelFelicidad, nivelEnergia);
        this.tamaño = tamaño;
        this.color = color;
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
      
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    @Override protected void hacerSonido() {
       nivelEnergia = nivelEnergia - 2; 
    if (nivelEnergia < 0) {
        nivelEnergia = 0;
    }
    System.out.println(nombre + " hace un parloteo");
    }
    
    @Override protected void jugar() {
        nivelEnergia = nivelEnergia - 10;  
    nivelFelicidad = nivelFelicidad + 5; 
    if (nivelEnergia < 0){ 
        nivelEnergia = 0;
    }
    if (nivelFelicidad > 100){ 
        nivelFelicidad = 100;
    }
    System.out.println(nombre +" juega en su jaula");
    }
    
    @Override protected void comer() {
    nivelEnergia = nivelEnergia + 10;
    if (nivelEnergia > 100) {
        nivelEnergia = 100;
    }
    System.out.println(nombre + " está comiendo.");
}

@Override
protected void dormir() {
    nivelEnergia = nivelEnergia + 20;
    if (nivelEnergia > 100) {
        nivelEnergia = 100;
    }
    System.out.println(nombre + " está durmiendo.");
}
@Override
public String toString() {
    return super.toString() + 
           ", Raza=" + raza + 
           ", Tamaño=" + tamaño + 
           ", Color=" + color;
}
}
