package learning;


	// TO INVOKE PARENT CLASS METHOD

//TO INVOKE PARENT CLASS METHOD

class Animal {
 void eat() {
     System.out.println("eating...");
 }
}

class Dog extends Animal {
 void eat() {
     System.out.println("eating bread..."); 
 }

 void bark() {
     System.out.println("barking...");
 }

 void work() {
     super.eat(); // calls Animal's eat() method
         // calls Dog's bark() method
 }
}

public class Super_Keyword {
 public static void main(String[] args) {
     Dog d = new Dog();
     d.work();
 }
}
