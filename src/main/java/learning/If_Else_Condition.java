package learning;

public class If_Else_Condition {

	public static void main(String[] args) {
		int[]age= {2,3,5,6,9,8,11,20,29,35,32,34,50,22,55,96,66,44};
		
		for(int elements:age) {
			
		if(elements % 2 ==0) {
			
			System.out.println(elements+ " is even");
		
		}else {
			
				System.out.println(elements+ " is odd");
			}
		}

	}

}
 