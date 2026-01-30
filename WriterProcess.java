import java.io.FileWriter;
import java.io.IOException;

public class WriterProcess {
    public static void main(String[] args) throws IOException {
        FileWriter writer = new FileWriter("shared.txt");
        writer.write("Messaggio dal processo A");
        writer.close();
        System.out.println("Messaggio scritto nel file");
    }
}
