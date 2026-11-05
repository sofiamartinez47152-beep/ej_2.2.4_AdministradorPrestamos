public class Main {
    public static void main(String[] args) {
        System.out.println("SIMULACIÓN DE MOSTRADORES DE BIBLIOTECA:\n");
        //Solicitamos la instancia del administrador de préstamos desde un mostrador
        AdministradorPrestamos mostrador1 = AdministradorPrestamos.getInstance();
        //Solicitamos la instancia desde otro mostrador
        AdministradorPrestamos mostrador2 = AdministradorPrestamos.getInstance();
        //Verificamos que ambos mostradores comparten el mismo objeto en memoria
        boolean mismaInstancia = (mostrador1 == mostrador2);
        System.out.println("¿Ambos mostradores utilizan exactamente el mismo administrador?: " +mismaInstancia);

        System.out.println("\nINICIO DE OPERACIONES DE PRÉSTAMO:");
        //Desde el mostrador 1 prestamos un ejemplar físico único
        mostrador1.registrarPrestamo("LIBRO-999-A", "Lucía Gómez", "05/11/2026");
        //El mostrador 2 intenta prestar exactamente el mismo ejemplar a otro socio
        System.out.println("\n[Intento desde Mostrador 2]:");
        mostrador2.registrarPrestamo("LIBRO-999-A", "Carlos Pérez", "05/11/2026"); //Esto debe fallar
        //Consultamos los préstamos activos desde el mostrador 2 para ver el estado actual
        mostrador2.mostrarPrestamosActivos();
        //Intentamos hacer una devolución inválida de un libro que no estaba prestado
        System.out.println("\n[Prueba de restricción de devolución]:");
        mostrador1.registrarDevolucion("LIBRO-888-Z"); //Debe rechazarlo sin romper nada
        //Registramos la devolución correcta del libro desde el mostrador 2
        System.out.println("\n[Procesando devolución]:");
        mostrador2.registrarDevolucion("LIBRO-999-A");
        //Ahora que el libro fue devuelto, el mostrador 1 intenta prestarlo nuevamente
        System.out.println("\n[Nuevo intento de préstamo tras la devolución]:");
        mostrador1.registrarPrestamo("LIBRO-999-A", "Carlos Pérez", "05/11/2026");
        //Estado final de los préstamos activos
        mostrador1.mostrarPrestamosActivos();
    }
}