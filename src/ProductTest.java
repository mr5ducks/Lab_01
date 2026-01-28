import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest
{
    Product prod1;
    Product prod2;
    @BeforeEach
    void setUp()
    {
        prod1 = new Product("Laptop", "Gaming Laptop", "P100", 1200.50);
        prod2 = new Product("Phone", "Smartphone", "P100", 800.00);
    }
    @Test
    void testConstructor()
    {
        assertEquals("Laptop", prod1.getName());
        assertEquals("Gaming Laptop", prod1.getDescription());
        assertEquals("P100", prod1.getID());
        assertEquals(1200.50, prod1.getCost(), 0.001);
    }
    @Test
    void testSetters()
    {
        prod1.setName("Tablet");
        prod1.setDescription("Android Tablet");
        prod1.setCost(300.99);
        assertEquals("Tablet", prod1.getName());
        assertEquals("Android Tablet", prod1.getDescription());
        assertEquals(300.99, prod1.getCost(), 0.001);
    }
    @Test
    void testToCSV()
    {
        String csv = prod1.toCSV();
        assertTrue(csv.startsWith("Laptop,Gaming Laptop,P100,"));
        assertTrue(csv.contains("1200"));
    }
    @Test
    void testToJSON()
    {
        String json = prod1.toJSON();
        assertTrue(json.contains("\"name\":\"Laptop\""));
        assertTrue(json.contains("\"ID\":\"P100\""));
    }
    @Test
    void testToXML()
    {
        String xml = prod1.toXML();
        assertTrue(xml.contains("<name>Laptop</name>"));
        assertTrue(xml.contains("<ID>P100</ID>"));
    }
    @Test
    void testEquals()
    {
        assertEquals(prod1, prod2);
    }
    @Test
    void testToString()
    {
        String result = prod1.toString();
        assertTrue(result.contains("Laptop"));
        assertTrue(result.contains("P100"));
    }
}