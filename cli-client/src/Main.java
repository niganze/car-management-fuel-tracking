import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {

    private static final String BASE_URL = "http://localhost:8080/api/cars";

    public static void main(String[] args) throws Exception {

        if (args.length == 0) {
            System.out.println("No command provided");
            return;
        }

        HttpClient client = HttpClient.newHttpClient();
        String command = args[0];

        switch (command) {

            case "create-car":
                createCar(client, args);
                break;

            case "add-fuel":
                addFuel(client, args);
                break;

            case "fuel-stats":
                fuelStats(client, args);
                break;

            default:
                System.out.println("Unknown command");
        }
    }

    // ---------------- COMMANDS ----------------

    private static void createCar(HttpClient client, String[] args) throws Exception {
        String brand = args[2];
        String model = args[4];
        int year = Integer.parseInt(args[6]);

        String json = String.format(
                "{\"brand\":\"%s\",\"model\":\"%s\",\"year\":%d}",
                brand, model, year
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Response: " + response.body());
    }

    private static void addFuel(HttpClient client, String[] args) throws Exception {
        long carId = Long.parseLong(args[2]);
        double liters = Double.parseDouble(args[4]);
        double price = Double.parseDouble(args[6]);
        int odometer = Integer.parseInt(args[8]);

        String json = String.format(
                "{\"liters\":%.2f,\"price\":%.2f,\"odometer\":%d}",
                liters, price, odometer
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + carId + "/fuel"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        client.send(request, HttpResponse.BodyHandlers.discarding());

        System.out.println("Fuel entry added");
    }

    private static void fuelStats(HttpClient client, String[] args) throws Exception {
        long carId = Long.parseLong(args[2]);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + carId + "/fuel/stats"))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Fuel Statistics:");
        System.out.println(response.body());
    }
}