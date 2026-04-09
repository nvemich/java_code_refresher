import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferReader_test {
    // public static void main(String[] args) throws IOException {
    //     BufferedReader br = new BufferedReader(new FileReader("example.txt"));

    // String line;
    // while ((line = br.readLine()) != null) {
    //     System.out.println(line);
    // }
    // }

    public static void main(String[] args) throws IOException {

        BufferedReader read = new BufferedReader(new InputStreamReader(System.in));
        String inputs = read.readLine();

        while (inputs != null && !inputs.isBlank()) {
            inputs = read.readLine();
        }
    }
}
