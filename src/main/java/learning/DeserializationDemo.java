package learning;
import java.io.*;

class Student implements Serializable {
    int stuRollNo;
    String stuName;
}

public class DeserializationDemo {
    public static void main(String[] args) {
        String fileName = "C:\\\\Users\\\\devpr\\\\OneDrive\\\\Documents\\\\serialization.txt";

        try {
            FileInputStream fis = new FileInputStream(fileName);
            ObjectInputStream ois = new ObjectInputStream(fis);

            Student obj = (Student) ois.readObject();
            System.out.println(obj.stuRollNo);
            System.out.println(obj.stuName);

            ois.close();
            fis.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
