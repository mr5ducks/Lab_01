import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import static java.nio.file.StandardOpenOption.CREATE;

public class ProductGenerator
{
    public static void main(String[] args)
    {
        SafeInputObj in = new SafeInputObj();
        ArrayList<Product> products = new ArrayList<>();
        boolean done;
        System.out.println("Product Data Entry");
        do
        {
            String id = in.getNonZeroLenString("Enter Product ID");
            String name = in.getNonZeroLenString("Enter Product Name");
            String description = in.getNonZeroLenString("Enter Product Description");
            double cost = in.getDouble("Enter Product Cost");
            products.add(new Product(name, description, id, cost));
            done = in.getYNConfirm("Are you done entering products");
        } while (!done);
        String fileName = in.getNonZeroLenString("Enter file name like ProductData.txt");
        Path file = Paths.get(System.getProperty("user.dir"), "src", fileName);
        try (BufferedWriter writer = Files.newBufferedWriter(file, CREATE))
        {
        for (Product p : products)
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