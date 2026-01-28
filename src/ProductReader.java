import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;

public class ProductReader
{
    public static void main(String[] args)
    {
        ArrayList<Product> products = new ArrayList<>();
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
                if(line.trim().isEmpty()) continue;
                String[] fields = line.split(",");
                Product p = new Product(
                        fields[0].trim(),
                        fields[1].trim(),
                        fields[2].trim(),
                        Double.parseDouble(fields[3].trim())
                );
                products.add(p);
            }
            reader.close();
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        System.out.printf("%-10s %-15s %-30s %-8s%n",
        "ID#", "Name", "Description", "Cost");
        System.out.println("==============================================================");
        for (Product p : products)
        {
            System.out.printf("%-10s %-15s %-30s $%-8.2f%n",
            p.getID(),
            p.getName(),
            p.getDescription(),
            p.getCost());
        }
    }
}
