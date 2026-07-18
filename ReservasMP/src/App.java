
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idMenu;
        int time;
        do {
            Menu.showMenu();
            String option = scanner.nextLine().trim();
            idMenu = Menu.transformOption(option);

            switch (idMenu) {
                case 1 -> {
                    System.out.println("Agendar una reserva...");
                    System.out.println("Ingrese el nombre del cliente:");
                    String name = scanner.nextLine().trim();
                    System.out.println("Ingrese la hora de la reserva (entre las 8 y las 17):");
                    
                    try {
                        time = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Hora inválida. Por favor, ingrese una hora válida.");
                        continue;
                    }
                    System.out.println("Ingrese el numero del servicio deseado:");
                    System.out.println("1. Corte");
                    System.out.println("2. Tinte");
                    System.out.println("3. Manicure");
                    int service;
                    try {
                        service = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Servicio inválido. Por favor, ingrese un servicio válido.");
                        continue;
                    }
                    Operations.dateReservation(name, time, service);
                }
                case 2 -> {
                    System.out.println("Listar todas las reservas del día...");
                    Operations.listReservations();
                }
                case 3 -> {
                    System.out.println("Cancelar una reserva por hora...");
                    System.out.println("Ingrese la hora de la reserva (entre las 8 y las 17):");
                    try {
                        time = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Hora inválida. Por favor, ingrese una hora válida.");
                        continue;
                    }
                    Operations.cancelReservation(time);
                }
                case 4 -> {
                    System.out.println("Ver el reporte del día...");
                    Operations.salesReport();
                }
                case 5 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida. Por favor, elige una opción válida.");
            }

        } while (idMenu != 5);

        scanner.close();
    }

}
