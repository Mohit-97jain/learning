import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.Charset;
import java.util.Random;


public class Main {
    public static void main(String[] args)  throws Exception {
        // The URL of your API running in Kubernetes (via port-forward)
        String messageText = args.length > 0 ? args[0] : "Default message";
      //  String id = args.length > 1 ? args[1] : "default_user";

        String url = "http://localhost:8181/api/messages";

        for (int i = 0; i < 10; i++) {


            // The JSON message you want to send
            String jsonBody = String.format("""
                  "text": "%s"
                }
                """,messageText);
// i am switchig branch
 // hi i am mohit

            // Create an HTTP client
            HttpClient client = HttpClient.newHttpClient();

            // Build the request
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            // Send the request and get the response
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Print the results
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Response Body: " + response.body());
            Thread.sleep(5);
        }
    }

    }
