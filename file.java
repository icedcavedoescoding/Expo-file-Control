import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

void main() {
    System.out.println("Welcome to Expo File Control!");

    Scanner fileControl = new Scanner(System.in);
    String fileCreate = fileControl.next();
    // create Folders
    if (fileCreate.equals("create")) {
        Path createDir = Paths.get("projectFolder");

        try {
           Files.createDirectories(createDir);
           System.out.println("Project folders successfully Created!");
        } catch (Exception e) {
            System.out.println("Failed to create Project Folders!");
            e.printStackTrace();
        }
    }

    if (fileCreate.equals("createF")) {
        try {
            File newFile = new File("document.txt");
            if (newFile.createNewFile()) {
                System.out.println("Files created Sucessfully!");
            } else {
                System.err.println("file already exists. Try changing File name!");
            }
        } catch (Exception e) {
            System.err.println("Failed to create Files!");
            e.printStackTrace();
        }
    }

    
}