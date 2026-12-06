import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;

public class WebServer {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(5001), 0
        );

        server.createContext("/", exchange -> {
            String response = "<html><body style='text-align:center; "
                + "font-family:Arial; margin-top:100px;'>"
                + "<h1>Hello! CI/CD Pipeline</h1>"
                + "<h2>Jenkins Build Successful</h2>"
                + "<h3>Welcome to localhost:5001</h3>"
                + "</body></html>";

            exchange.getResponseHeaders().set(
                "Content-Type", "text/html; charset=UTF-8"
            );

            exchange.sendResponseHeaders(
                200, response.getBytes("UTF-8").length
            );

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes("UTF-8"));
            os.close();
        });

        server.start();
        System.out.println("Server running at http://localhost:5001");
    }
}