
public class Validator {

    public static boolean validOption(int option) {
       return option >= 1 && option <= 5;
    }

    public static boolean validTime(int time) {
        return time >= 8 && time <= 17;
    }

    public static boolean validName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean validService(int service) {
        return service == 1 || service == 2 || service == 3;
    }

}
