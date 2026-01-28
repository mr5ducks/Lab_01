import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PersonTest
{
    Person p1;
    Person p2;
    @BeforeEach
    void setUp()
    {
        p1 = new Person("Josh", "Joshington", "12345", "Mr.", 2000);
        p2 = new Person("Jane", "Janeington", "12345", "Dr.", 1995);
    }
    @Test
    void testConstructor()
    {
        assertEquals("Josh", p1.getFirstName());
        assertEquals("Joshington", p1.getLastName());
        assertEquals("12345", p1.getID());
        assertEquals("Mr.", p1.getTitle());
        assertEquals(2000, p1.getYOB());
    }
    @Test
    void testSetters()
    {
        p1.setFirstName("Mike");
        p1.setLastName("Guy");
        p1.setTitle("Prof.");
        p1.setYOB(1985);
        assertEquals("Mike", p1.getFirstName());
        assertEquals("Guy", p1.getLastName());
        assertEquals("Prof.", p1.getTitle());
        assertEquals(1985, p1.getYOB());
    }
    @Test
    void testFullName()
    {
        assertEquals("Josh Joshington", p1.fullName());
    }
    @Test
    void testFormalName()
    {
        assertEquals("Mr. Josh Joshington", p1.formalName());
    }
    @Test
    void testGetAgeCurrentYear()
    {
        int expectedAge = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR) - 2000;
        assertEquals(expectedAge, p1.getAge());
    }
    @Test
    void testGetAgeSpecificYear()
    {
        assertEquals(25, p1.getAge(2025));
    }
    @Test
    void testToCSV()
    {
        assertEquals("Josh,Joshington,12345,Mr.,2000", p1.toCSV());
    }
    @Test
    void testToJSON()
    {
        String json = p1.toJSON();
        assertTrue(json.contains("\"firstName\":\"Josh\""));
        assertTrue(json.contains("\"lastName\":\"Joshington\""));
        assertTrue(json.contains("\"ID\":\"12345\""));
    }
    @Test
    void testToXML()
    {
        String xml = p1.toXML();
        assertTrue(xml.contains("<firstName>Josh</firstName>"));
        assertTrue(xml.contains("<lastName>Joshington</lastName>"));
        assertTrue(xml.contains("<ID>12345</ID>"));
    }
    @Test
    void testEquals()
    {
        assertEquals(p1, p2);
    }
    @Test
    void testToString()
    {
        String result = p1.toString();
        assertTrue(result.contains("Mr. Josh Joshington"));
        assertTrue(result.contains("12345"));
    }
}