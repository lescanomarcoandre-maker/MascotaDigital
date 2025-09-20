// Lescano Leon Marco Andre
package ejercicio4;

public class ConejoDigital extends MascotaDigital {
    
    private int agilidad;
    private String tipoPelaje;
    private String colorOjos;
    
    public void saltar() {
    nivelEnergia = nivelEnergia - 8;
    nivelFelicidad = nivelFelicidad + 6;
    if (nivelEnergia < 0)  {nivelEnergia = 0;}
    if (nivelFelicidad > 100) {nivelFelicidad = 100;}
    System.out.println(nombre + " dio un gran salto.");
}
    
    public void escarbar() {
    nivelEnergia = nivelEnergia - 15;
    nivelFelicidad = nivelFelicidad + 12;
    if (nivelEnergia < 0) {nivelEnergia = 0;}
    if (nivelFelicidad > 100) {nivelFelicidad = 100;}
    System.out.println(nombre + " está escarbando la tierra️.");
}

    public ConejoDigital() {
        agilidad = 0;
        tipoPelaje=null;
        colorOjos=null;
    }

    public ConejoDigital(int agilidad, String tipoPelaje, String colorOjos, String nombre, int nivelFelicidad, int nivelEnergia) {
        super(nombre, nivelFelicidad, nivelEnergia);
        this.agilidad = agilidad;
        this.tipoPelaje = tipoPelaje;
        this.colorOjos = colorOjos;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public void setAgilidad(int agilidad) {
        if (agilidad<0 || agilidad>10) {
            System.out.println("Error, el nivel de agilidad no puede ser mayor a 10 o menor que 0");
        } else {
        this.agilidad = agilidad;
        }
    }

    public String getTipoPelaje() {
        return tipoPelaje;
    }

    public void setTipoPelaje(String tipoPelaje) {
        this.tipoPelaje = tipoPelaje;
    }

    public String getColorOjos() {
        return colorOjos;
    }

    public void setColorOjos(String colorOjos) {
        this.colorOjos = colorOjos;
    }
    
    @Override protected void hacerSonido() {
        nivelEnergia = nivelEnergia - 2; 
    if (nivelEnergia < 0) {nivelEnergia = 0;}
    System.out.println(nombre + " hace un chillido");
    }
    
    @Override protected void jugar() {
        nivelEnergia = nivelEnergia - 5;
    nivelFelicidad = nivelFelicidad + 7;
    if (nivelEnergia < 0) {
        nivelEnergia = 0;
    }
    if (nivelFelicidad > 100) {
        nivelFelicidad = 100;
    }
    System.out.println(nombre + " juega a saltar obstáculos");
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
           ", Agilidad=" + agilidad +
           ", Tipo de Pelaje=" + tipoPelaje +
           ", Color de Ojos=" + colorOjos;
}
}