package Level7;
import java.io.FileWriter;
import java.io.IOException;

public class FileIO {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("receipt.txt");
            writer.write("Java eCitizen Receipt\nStatus: Success");
            writer.close();
            System.out.println("File saved successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred during saving.");
        }
    }
}