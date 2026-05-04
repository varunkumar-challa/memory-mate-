package memorymate;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DiaryManager {

    private static final String FOLDER_NAME = "DiaryEntries";

    static {
        File folder = new File(FOLDER_NAME);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }

    public static void saveEntry(String content) {
        String date = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        File file = new File(FOLDER_NAME + "/" + date + ".txt");

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static File[] getAllEntries() {
        File folder = new File(FOLDER_NAME);
        return folder.listFiles((dir, name) -> name.endsWith(".txt"));
    }

    public static String readEntry(String fileName) {
        File file = new File(FOLDER_NAME + "/" + fileName);
        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return content.toString();
    }
    public static void deleteEntry(String fileName) {
    File file = new File(FOLDER_NAME + "/" + fileName);
    if (file.exists()) {
        file.delete();
    }
}

}
