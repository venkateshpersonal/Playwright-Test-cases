package Tests;

interface Animals {
    void eat();
}

class Dog implements Animals {
    public void eat() {
        System.out.println("Dog is eating");
    }
}

public class Interface_Abstraction 

{
    public static void main(String[] args) {
    	
    	
       Animals a= new Dog(); // abstraction + polymorphism
        a.eat();
               
        
//        Using the interface reference (Animals a = new Dog();) demonstrates that you understand:
//
//        	Abstraction: You’re hiding the implementation details (Dog) behind the interface (Animals).
//
//        	Polymorphism: The same reference (Animals a) could point to different objects (Dog, Cat, etc.), and the correct eat() method will be called at runtime.
    }
}
