//Lescano Leon Marco Andre
package ejercicio4;
import java.io.*;
public class PruebaMascotas {

    public static void main(String[] args) throws IOException { BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    
    String nombrem;
    int nivelenergia;
    int nivelfelicidad;
    
        System.out.print("Ingrese el nombre de la mascota digital Padre:");
        nombrem = br.readLine().toUpperCase();
        System.out.print("Ingrese el nivel de energia:");
        nivelenergia = Integer.parseInt(br.readLine());
        System.out.print("Ingrese el nivel de felicidad:");
        nivelfelicidad = Integer.parseInt(br.readLine());
        MascotaDigital md1 = new MascotaDigital (nombrem, nivelenergia, nivelfelicidad);
        System.out.println("\n*** DATOS MASCOTA DIGITAL***");
        System.out.print(md1.toString());
        
       System.out.println("\n*** DATOS DE PERRO Y GATO DIGITAL***");
        LoroDigital loro1;
        ConejoDigital conejo1;
       
    loro1 = new LoroDigital("Loro amazónico","Grande","Rojo", "Duck", 20, 20);
    conejo1 = new ConejoDigital(8, "Esponjoso", "Verdes", "Bola de nieve", 40, 70);
    
    System.out.println(loro1.getNombre() + " -> Felicidad: " + loro1.getNivelFelicidad() + ", Energía: " + loro1.getNivelEnergia());
    System.out.println(conejo1.getNombre() + " -> Felicidad: " + conejo1.getNivelFelicidad() + ", Energía: " + conejo1.getNivelEnergia());

    System.out.println("\n=== Acciones ===");
    loro1.jugar();
    conejo1.jugar();
    loro1.comer();
    conejo1.dormir();
    loro1.hacerSonido();
    conejo1.hacerSonido();

    System.out.println("\n=== Estado final ===");
    System.out.println(loro1.getNombre() + " -> Felicidad: " + loro1.getNivelFelicidad() + ", Energía: " + loro1.getNivelEnergia());
    System.out.println(conejo1.getNombre() + " -> Felicidad: " + conejo1.getNivelFelicidad() + ", Energía: " + conejo1.getNivelEnergia());
    }
    
}
