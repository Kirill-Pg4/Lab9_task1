public class NpeGenerator {

    public static void generateNullPointer() {
        String text = null;
        int length = text.length();
        System.out.println("String length: " + length);
    }
}
