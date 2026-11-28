package learning;

import java.util.*;
import java.lang.*;
import java.io.*;

class OverloadingDemo {
    int sum(int a, int b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }

    String sum(String a, String b) {
        return a + b;
    }
}

class Main {
    public static void main(String[] args) {
        OverloadingDemo obj = new OverloadingDemo();

        int result1 = obj.sum(5, 7);
        int result2 = obj.sum(5, 7, 8);
        String result3 = obj.sum("Indian ", "Programmer");

        System.out.println(result1); // 12
        System.out.println(result2); // 20
        System.out.println(result3); // Indian Programmer
    }
}

//same program without return keyword//
/*
import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class OverloadingDemo {
    void sum(int a, int b) {
        System.out.println(a + b);
    }

    void sum(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    void sum(String a, String b) {
        System.out.println(a + b);
    }
}

class Main {
    public static void main(String[] args) {
        OverloadingDemo obj = new OverloadingDemo();
        obj.sum(5, 7);                      // calls sum(int, int)
        obj.sum(5, 7, 8);                   // calls sum(int, int, int)
        obj.sum("Indian ", "Programmer");  // calls sum(String, String)
    }
}

*/


