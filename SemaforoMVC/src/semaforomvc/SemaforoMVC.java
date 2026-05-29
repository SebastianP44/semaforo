
package semaforomvc;

import Controlador.ControladorSemaforo;
import Modelo.Semaforo;
import Vista.VistaSemaforo;

/**
 *
 * @author SANTIAGO BACUILIMA
 */
public class SemaforoMVC {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //  Intanciar un semaforo con id y ubicacion (Paquete Modelo)
        Semaforo semaforo = new Semaforo("1234", "Ricaurte");
        
        //  Setteamos el nuevo estado
        semaforo.setEstado("rojo");
        
        /*
        Setteamos el valor del tiempo para que si de primeras el usuario
        muestra informacion salga el tiempo pertinente
        */
        semaforo.setTiempo(5);
        
        //  Intancia la vista
        VistaSemaforo vista = new VistaSemaforo();
        
        //  Instancia el controlador pasando
        ControladorSemaforo controlador = new ControladorSemaforo(semaforo, vista);
        
        //  Inicia el programa
        controlador.iniciar();
        
        
    }
    
}
