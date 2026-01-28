public class ObjInputTest
{
    public static void main(String[] args)
    {
        SafeInputObj in = new SafeInputObj();
        String name = in.getNonZeroLenString("Enter your name");
        int age = in.getRangedInt("Enter your age", 1, 1000);
        double gpa = in.getRangedDouble("Enter your GPA", 0, 4);
        boolean ok = in.getYNConfirm("Do you want to continue");
        String id = in.getRegExString("Enter an ID like A123", "[A-Z]\\d{3}");
        System.out.println("\n--- Results ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("Continue? " + ok);
        System.out.println("ID: " + id);
    }
}