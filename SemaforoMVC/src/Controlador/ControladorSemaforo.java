
package Controlador;

import Vista.VistaSemaforo;
import Modelo.Semaforo;

/**
 *
 * @author SANTIAGO BACUILIMA
 */
public class ControladorSemaforo {
    
    //  Atributos de las clases modelo y la clase vista
    private Semaforo semaforo;
    private VistaSemaforo vista;
    
    //  Contructores
    public ControladorSemaforo() {
    }

    public ControladorSemaforo(Semaforo semaforo, VistaSemaforo vista) {
        
        /*
        Instanciamos el semaforo como objeto para poder ocuparlo en el main
        Sin necesidad de llamar al pequete modelo
        */
        this.semaforo = semaforo; 
        this.vista = vista;
    }
    
    //  Metodos propios
    public void iniciar() {
        
        int opcion = 0;
        while (opcion != 3) {
            
            opcion = vista.mostrarMenu();
            switch(opcion) {
                case 1:     //  Cambiar Estado
                    procesarCambio();
                    vista.mostrarMensaje("Nuevo estado del semaforo: " 
                            + semaforo.mostrarDatos());
                    break;
                case 2:     //  Mostrar informacion
                    vista.mostrarMensaje(semaforo.mostrarDatos());
                    break;
                case 3:     //  Salir
                    vista.mostrarMensaje("\nSaliendo ..."
                            + "\nMuchas gracias por ocuparmeeee <3");
                    break;
                default:
                    vista.mostrarMensaje("\nERROR: Opcion no valida...."
                            + " Vuelva a escoger una opcion correcta");
                    break;  
            }
            
        }
        
    }
    
    public  void procesarCambio() {
        semaforo.cambiarEstado();
        vista.mostrarMensaje("\nEl cambio ha sido realizado correctamente");
    }
    
    public void mostrarInformacion(String msg) {
        vista.mostrarMensaje(msg);
    }
    
    
    
}
