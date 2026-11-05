import java.util.HashMap;
import java.util.Map;
public class AdministradorPrestamos {
    //Atributo estático privado que almacena la única instancia
    private static AdministradorPrestamos instanciaUnica;
    //Un mapa para llevar el control de los ejemplares prestados
    //Clave: ID del ejemplar físico (ej: "L-001") | Valor: Nombre del socio (ej: "Sofía")
    private Map<String, String> ejemplaresPrestados;
    //Constructor privado para evitar que usen 'new AdministradorPrestamos()' afuera
    private AdministradorPrestamos(){
        this.ejemplaresPrestados = new HashMap<>();
        System.out.println("Administrador Único de Préstamos inicializado.");
    }
    //Metodo estático de acceso público
    public static AdministradorPrestamos getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if (instanciaUnica == null) {
            //Se crea por primera vez
            instanciaUnica = new AdministradorPrestamos();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Metodo para registrar un préstamo indicando el ID del ejemplar, el socio y la fecha
    public boolean registrarPrestamo(String idEjemplar, String socio, String fecha){
        //Impedir el préstamo de un ejemplar que ya se encuentre prestado
        if(ejemplaresPrestados.containsKey(idEjemplar)){
            System.out.println("Error: El ejemplar [" +idEjemplar+ "] ya se encuentra prestado a " +ejemplaresPrestados.get(idEjemplar)+ ".");
            return false;//Rechaza la operación de registrar el préstamo
        }
        //Si está libre, lo guardamos en el mapa asociando el ID del ejemplar con el socio
        ejemplaresPrestados.put(idEjemplar, socio);
        System.out.println("Préstamo exitoso: Ejemplar [" +idEjemplar+ "] entregado a " +socio+ " el " +fecha+ ".");
        return true;
    }
    //Metodo para registrar devoluciones y habilitar nuevamente el ejemplar
    public boolean registrarDevolucion(String idEjemplar){
        //Restricción: Una devolución de un ejemplar sin préstamo activo debe rechazarse
        if(!ejemplaresPrestados.containsKey(idEjemplar)){
            System.out.println("Error: El ejemplar [" +idEjemplar+ "] no figura como prestado actualmente.");
            return false; //Rechaza sin modificar nada
        }
        //Si estaba prestado, lo removemos del mapa para que vuelva a estar disponible
        ejemplaresPrestados.remove(idEjemplar);
        System.out.println("Devolución exitosa: El ejemplar [" +idEjemplar+ "] ya está disponible nuevamente.");
        return true;
    }
    //Metodo para mostrar todos los préstamos activos
    public void mostrarPrestamosActivos(){
        System.out.println("\nLISTA DE PRÉSTAMOS ACTIVOS:");
        if(ejemplaresPrestados.isEmpty()){
            System.out.println("No hay préstamos activos en este momento.");
        }else{
            //Recorre el mapa y muestra qué socio tiene qué ejemplar
            for (String id : ejemplaresPrestados.keySet()) {
                System.out.println("Ejemplar ID: " + id + " | Prestado a: " + ejemplaresPrestados.get(id));
            }
        }
    }
}
