package learning;
public class ReverseEachWord {
    public static void main(String[] args) {
        String str = "ABCD EFGH";
        String[] words = str.split(" ");  // Split by space
        String result = "";

        for (String word : words) {
            StringBuffer sb = new StringBuffer(word);
            result += sb.reverse().toString()+" ";
        }

        System.out.println("Original String: " + str);
        System.out.println("Reversed Each Word: " + result.trim());
    }
}
