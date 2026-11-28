package learning;

public class Split_Method {

	public static void main(String[] args) {
		String intro = "my name is trivendra 123 45";
		String[] parts = intro.split(" ");
		System.out.println("No. of words: " + parts.length);

		for (String part : parts) {
			
			// ("\\d+")  is checking if the string part contains a digits.
			
		    if (part.matches("\\d+")) {
		        int num = Integer.parseInt(part);
		        System.out.println("Number found: " + num);
		    } else {
		        System.out.println("Word found: " + part);
		    }
		}


}
}

