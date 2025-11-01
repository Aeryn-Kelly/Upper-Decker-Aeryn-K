import java.io.*;

public class Main {
    public static void main(String[] args) {

        String filePath = "deleteSpaces.txt";
        //assigns filePath a name

        System.out.println("Delete All Spaces From This String");
        //Starting string

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("Delete All Spaces From This String");
            System.out.println("File has been written");
        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file");
        } catch (IOException e) {
            System.out.println("Problem write file");
        }

        //makes a file and makes sure there is nothing wrong with it

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath));){
            String line;
            while ((line = reader.readLine()) != null){
                //takes out all the spaces
                String result = line.replaceAll("[ ]", "");
                System.out.println(result);
            }
        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file");
        }
        catch(IOException e){
            System.out.println("IO Exception");
            //reads file and takes out all the spaces and prints new text

        }
    }
}



