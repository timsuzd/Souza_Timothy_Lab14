import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JFileChooser;

public class FileScan {
    void main(String[] args){
        File selectedFile;

        if (args.length == 1) {
            selectedFile = new File(args[0]);
        }
        else if (args.length == 0) {
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File("."));
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
            }
            else {
                IO.println("No file selected.");
                return;
            }
        }
        else {
            IO.println("Please enter only one file name.");
            return;
        }

        try {
            scanFile(selectedFile);
        }
        catch (IOException e) {
            IO.println("Error reading file: " + e.getMessage());
        }
    }

    public static void scanFile(File selectedFile) throws IOException {
        Path file = selectedFile.toPath();
        String rec = "";
        int line = 0;
        int stringLength = 0;
        int words = 0;

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            while ((rec = reader.readLine()) != null) {
                line++;
                stringLength += rec.length();
                if (!rec.trim().isEmpty()) {
                    words += rec.trim().split("\\s+").length;
                }
                IO.println("Line " + line + ": " + rec);
            }
        }

        IO.println("\nData file read!");
        IO.println("File name: " + selectedFile.getName());
        IO.println("File path: " + selectedFile.getAbsolutePath());
        IO.println("Number of characters: " + stringLength);
        IO.println("Number of words: " + words);
        IO.println("Number of lines: " + line);
    }
}
