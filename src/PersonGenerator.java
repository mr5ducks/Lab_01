import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import static java.nio.file.StandardOpenOption.CREATE;
public class PersonGenerator
{
    public static void main(String[] args)
    {
        SafeInputObj in = new SafeInputObj();
        ArrayList<Person> people = new ArrayList<>();
        boolean done;
        System.out.println("Person Data Entry");
        do
        {
            String id = in.getNonZeroLenString("Enter ID");
            String firstName = in.getNonZeroLenString("Enter First Name");
            String lastName = in.getNonZeroLenString("Enter Last Name");
            String title = in.getNonZeroLenString("Enter Title");
            int yob = in.getRangedInt("Enter Year of Birth", 1940, 2010);
            people.add(new Person(firstName, lastName, id, title, yob));
            done = in.getYNConfirm("Are you done entering records");
        } while (!done);
        String fileName = in.getNonZeroLenString("Enter file name like PersonData.txt");
        Path file = Paths.get(System.getProperty("user.dir"), "src", fileName);
        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE))
        {
            for (Person p : people)
            {
                writer.write(p.toCSV());
                writer.newLine();
            }
            System.out.println("File written successfully.");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}