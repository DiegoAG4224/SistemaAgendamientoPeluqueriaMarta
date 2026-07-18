
public class Menu {

    public static void showMenu() {
        System.out.println("===== Peluquería Marta - Reservas =====");
        System.out.println("1. Agendar una reserva");
        System.out.println("2. Listar todas las reservas del día");
        System.out.println("3. Cancelar una reserva por hora");
        System.out.println("4. Ver el reporte del día");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    public static int transformOption(String option) {
        try {
            int optionInt = Integer.parseInt(option);
            if (Validator.validOption(optionInt)) {
                return optionInt;
            }
        } catch (NumberFormatException e) {
            return 0;
        }
        return 0;
    }
}
