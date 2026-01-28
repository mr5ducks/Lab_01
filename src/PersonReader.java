import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
public class PersonReader
{
    public static void main(String[] args)
    {
        ArrayList<Person> people = new ArrayList<>();
        JFileChooser chooser = new JFileChooser();
        File workingDirectory = new File(System.getProperty("user.dir") + "\\src");
        chooser.setCurrentDirectory(workingDirectory);
        int result = chooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION)
        {
            System.out.println("No file selected");
            return;
        }
        File selectedFile = chooser.getSelectedFile();
        Path file = selectedFile.toPath();
        try
        {
            BufferedReader reader = Files.newBufferedReader(file);
            String line;
            while ((line = reader.readLine()) != null)
            {
                String[] fields = line.split(",");
                Person p = new Person(
                        fields[0].trim(),
                        fields[1].trim(),
                        fields[2].trim(),
                        fields[3].trim(),
                        Integer.parseInt(fields[4].trim())
                );
                people.add(p);
            }
            reader.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        System.out.printf("%-20s %-15s %-5s%n", "Full Name", "ID", "Age");
        System.out.println("==============================================");
        for (Person p : people)
        {
            System.out.printf("%-20s %-15s %-5d%n",
                    p.fullName(),
                    p.getID(),
                    p.getAge());
        }
    }
}