package healthclubsystem_final.filehandler;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    /* ===================== READ ===================== */

    public static List<String> readFile(String path) {
        List<String> lines = new ArrayList<>();
        File file = new File(path);

        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    lines.add(line);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lines;
    }

    /* ===================== WRITE (OVERWRITE) ===================== */

    public static void writeFile(String path, List<String> data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (String line : data) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* ===================== APPEND ===================== */

    public static void appendToFile(String path, String line) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) {
            bw.write(line);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
