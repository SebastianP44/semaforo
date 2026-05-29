
package Vista;

import java.util.Scanner;

/**
 *
 * @author SANTIAGO BACUILIMA
 */
public class VistaSemaforo {
    
    //  Metodos propios
    public int mostrarMenu() {
        
        Scanner teclado = new Scanner(System.in);
        int opcion;
       
        System.out.println("\n***** MENU SEMAFORO *****\n");
        System.out.println("1. Cambiar Estado");
        System.out.println("2. Mostrar informacion del semaforo");
        System.out.println("3. Salir\n");
        System.out.print("Seleccione una opcion: ");
        opcion = teclado.nextInt();
        
        return opcion;
    }
    
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
    
}
