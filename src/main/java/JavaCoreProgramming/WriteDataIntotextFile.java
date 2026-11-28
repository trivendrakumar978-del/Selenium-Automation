package JavaCoreProgramming;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteDataIntotextFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String file_path="C:\\Users\\devpr\\Downloads\\textfile.txt";
FileWriter fw=new FileWriter(file_path);
BufferedWriter bw=new BufferedWriter(fw);
bw.write("Key Points:");
bw.write("\nReads character-by-character.");
bw.write("\nNot very fast.");
bw.write("\nLow-level reader.");
System.out.println("Finished!!!");
bw.close();
	}

}
