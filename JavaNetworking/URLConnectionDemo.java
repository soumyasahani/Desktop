import java.net.*;
import java.io.*;

public class URLConnectionDemo {
    public static void main(String[] args) {
        try {
            URL url = URI.create("https://www.google.com").toURL();

            URLConnection connection = url.openConnection();

            System.out.println("Content Type: "
                    + connection.getContentType());

            System.out.println("Content Length: "
                    + connection.getContentLength());

            System.out.println("URL: "
                    + connection.getURL());

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}