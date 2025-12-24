package co.istad.exception;
import javax.imageio.IIOException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class ExceptionApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter menu option");
            int op = Integer.parseInt(scanner.nextLine());
            Path path = null;

            switch (op) {
                case 1 -> path = Paths.get("src/co/istad/exception/data.txt");
                case 2 -> path = Paths.get("src/co/istad/exception/data2.txt");
                default -> throw new IllegalStateException("Invalid menu option");
            }
            String data = Files.readString(path);
            System.out.println("Data is " + data);
            if (data.equals("Telegram")) ;
            return;
        } catch (IOException | NumberFormatException | IllegalStateException e) {
           System.out.println(e.getClass().getSimpleName()+":" + e.getMessage());
        }finally {
            System.out.println("I am finally Block");
        }
    }
}
