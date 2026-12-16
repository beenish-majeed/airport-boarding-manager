import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "passengers.txt";

    // Saves every passenger to passengers.txt (replaces the old file)
    public static void save(ArrayList<Passenger> passengers) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
        for (Passenger p : passengers) {
            writer.write(p.toFileLine());
            writer.newLine();
        }
        writer.close();
        System.out.println("Saved " + passengers.size() + " passengers.");
    }

    // Reads passengers back from passengers.txt, line by line
    public static ArrayList<Passenger> load() throws IOException {
        ArrayList<Passenger> passengers = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No saved file found.");
            return passengers;
        }

        BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        while ((line = reader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                passengers.add(Passenger.fromFileLine(line));
            }
        }
        reader.close();
        return passengers;
    }
}