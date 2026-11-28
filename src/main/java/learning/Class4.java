package learning;

public class Class4 {
	//class variable
	 //int count=0; //non-static variable give s1=s2=s3
	static int count=0; //static variable give s1=1,s2=2,s3=3,........
	Class4()
	{
		count++;
		System.out.println(count);
	}

	public static void main(String[] args) {
		Class4 s1=new Class4();
		Class4 s2=new Class4();
		Class4 s3=new Class4();
		
	}

}
