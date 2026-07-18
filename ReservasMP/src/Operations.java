
public class Operations {

    private static final int MAX_RESERVATIONS = 10;
    private static final String[] services = { "Corte", "Tinte", "Manicure" };
    private static final double[] servicePrices = { 25000.0, 60000.0, 30000.0 };
    private static int currentReservations = 0;
    private static final String[] customerNames = new String[MAX_RESERVATIONS];
    private static final int[] reservationTimes = new int[MAX_RESERVATIONS];
    private static final int[] reservedServices = new int[MAX_RESERVATIONS];

    public static void dateReservation(String name, int time, int service) {
        for (int i=0; i < currentReservations; i++) {
            if (reservationTimes[i] == time) {
                System.out.println("La hora " + time + " ya está reservada. Por favor, elige otra hora.");
                return;
            }
        }
        if (Validator.validName(name)&&Validator.validTime(time)&&Validator.validService(service)&&currentReservations < MAX_RESERVATIONS) {
            customerNames[currentReservations] = name;
            reservationTimes[currentReservations] = time;
            reservedServices[currentReservations] = service;
            currentReservations++;
            System.out.println("Reserva agendada correctamente.");
            
        } else if(currentReservations >= MAX_RESERVATIONS){
            System.out.println("Agenda llena. No se pudo agendar la reserva.");
        }
        else{
            System.out.println("Datos inválidos. No se pudo agendar la reserva.");
            
        }
    }

    public static void cancelReservation(int time) {
        boolean reservationFound = false;
        if (Validator.validTime(time)) {
            for (int i = 0; i < currentReservations; i++) {
                if (reservationTimes[i] == time) {
                    reservationFound = true;
                    for (int j = i; j < currentReservations - 1; j++) {
                        customerNames[j] = customerNames[j + 1];
                        reservationTimes[j] = reservationTimes[j + 1];
                        reservedServices[j] = reservedServices[j + 1];
                    }
                    currentReservations--;
                    System.out.println("Reserva cancelada correctamente.");
                }
            }
            if (!reservationFound) {
                System.out.println("No se encontró una reserva con esa hora.");
            }
        } else {
            System.out.println("Datos inválidos. No se pudo cancelar la reserva.");
        }
    }

    public static void listReservations() {
        if (currentReservations <= 0) {
            System.out.println("No hay reservas para el día.");
        } else {
            System.out.println("Reservas del día:");
            for (int i = 0; i < currentReservations; i++) {
                System.out.println("Cliente: " + customerNames[i] + ", Hora: " + reservationTimes[i] + ", Servicio: " + services[reservedServices[i] - 1]);
            }
        }
    }

    public static void salesReport(){
        if (currentReservations <= 0) {
            System.out.println("No hay reservas para el día.");
        } else {
            double totalSales = 0.0;
            System.out.println("Reporte de ventas del día:");
            for (int i = 0; i < currentReservations; i++) {
                double subtotal = servicePrices[reservedServices[i]-1];
                totalSales += subtotal;
                System.out.println("Cliente: " + customerNames[i] + ", Hora: " + reservationTimes[i] + ", Servicio: " + services[reservedServices[i] - 1] + ", Precio: $" + subtotal);
            }
            System.out.println("Total de ventas del día: $" + totalSales);
            System.out.println("Total de reservas del día: " + currentReservations);
        }
    }
}
