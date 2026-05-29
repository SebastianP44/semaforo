
package Modelo;

/**
 *
 * @author SAMTIAGO BACUILIMA
 */
public class Semaforo {
    
    //  Atributos
    private String id;
    private String ubicacion;
    private String estado;
    private int tiempo;
    
    //  Contructores
    public Semaforo() {
    }

    public Semaforo(String id, String ubicacion) {
        this.id = id;
        this.ubicacion = ubicacion;

    }
    
    // Getters y setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }
    
    //  Metodos propios
    public void cambiarEstado() {
        
        if (("rojo").equalsIgnoreCase(estado)) {
            estado = "Verde";
            tiempo = 4;
        } else if (("Amarillo").equalsIgnoreCase(estado)) {
            estado = "rojo";
            tiempo = 5;
        } else if (("Verde").equalsIgnoreCase(estado)) {
            estado = "amarillo";
            tiempo = 2;
        } else {
            System.out.println("\nEstado no reconocido");
        }
        
    }
    
    public String mostrarDatos() {
        return "\nSemaforo:\nIdentificacion: " + id + "\nUbicacion: " 
                + ubicacion + "\nEstado: " + estado + "\nTiempo: " + tiempo;
    }
    
}
