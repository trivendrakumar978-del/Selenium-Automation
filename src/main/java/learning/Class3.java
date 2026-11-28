package learning;

public class Class3 {
	//class variable
	int roll;//non-static variable b/c unique for each 
	String studentname;//non-static variable b/c unique for each 
	
	static String collegename="aligarh muslim university"; // static variable b/c same for each student

	public static void main(String[] args) {
		 Class3 student1=new  Class3();
		 student1.studentname="amit kumar";
				 student1.roll=100;
				 System.out.println("Name:"+(student1.studentname).toUpperCase()+"\n"+"Roll number:"+student1.roll+"\n "+"College Name:"+(student1.collegename).toUpperCase());
				 
	}

}
