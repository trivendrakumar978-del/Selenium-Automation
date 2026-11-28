package learning;

public class try_Catch {

    public static void main(String[] args) {
        String intro = "my name is trivendra 123 45";
        String[] parts = intro.split(" ");
        System.out.println("No. of words: " + parts.length);

        for (String part : parts) {
            try {
                int num = Integer.parseInt(part); // try converting to number
                System.out.println("Number found: " + num);
            } catch (NumberFormatException e) { // catches non-numeric values
                System.out.println("Word found: " + part);
            }
        }
    }
}
