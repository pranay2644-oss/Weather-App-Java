import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== WEATHER APP =====");

        System.out.print("Enter city name: ");
        String city = scanner.nextLine();

        WeatherService service = new WeatherService();
        service.getWeather(city);

        scanner.close();
    }
}