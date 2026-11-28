package JavaCoreProgramming;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ReadDataFromTextFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
//String file_path=("C:\\Users\\devpr\\Downloads\\simple-books-api.txt");

/*
 /Approach 1;
// to Open The File We use fileReader Class
FileReader fr=new FileReader(file_path);
//To rea The File We use BufferedReader Class
BufferedReader br=new BufferedReader (fr);
String text;
while( (text=br.readLine())!=null)
{
	System.out.println(text);
	br.close;
}
*/
//Approach 2:
		/*
		File file=new File("C:\\Users\\devpr\\Downloads\\simple-books-api.txt");
Scanner sc=new Scanner(file);
 
while(sc.hasNextLine())
{
	System.out.println(sc.nextLine());
	}
*/
		
		//Approach 3:
		
		File file=new File("C:\\Users\\devpr\\Downloads\\simple-books-api.txt");
Scanner sc=new Scanner(file);
sc.useDelimiter("\\Z");
System.out.println(sc.next());
}
}