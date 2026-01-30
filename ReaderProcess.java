import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReaderProcess {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("shared.txt"));
        String message = reader.readLine();
        reader.close();
        System.out.println("Messaggio letto: " + message);
    }
}
