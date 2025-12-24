package co.istad.exception;

import java.io.*;

public class DemoTryWithResource {
    public static void main(String[] args) throws FileNotFoundException {
       try(BufferedReader bufferedReader = new BufferedReader( new FileReader("src/co/istad/exception/data.txt")
       )){
           bufferedReader.lines().forEach(line -> System.out.println(line));
       } catch (IOException e){
           System.out.println(
                   "File not found: " + e.getMessage()
           );
       }
    }
}
