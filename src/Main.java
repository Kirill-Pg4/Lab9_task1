public class Main {

    public static void main(String[] args) {
        System.out.println("Program start");

        try {
            NpeGenerator.generateNullPointer();
        } catch (NullPointerException e) {
            System.out.println("An error occurred: attempt to access a null reference.");
            e.printStackTrace();
            System.out.println("Exception information: " + e.toString());
        }

        System.out.println("Program end");
    }
}
