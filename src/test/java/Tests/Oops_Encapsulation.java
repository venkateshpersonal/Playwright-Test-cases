package Tests;

class Student
{
    // private variable (hidden from outside)
    private String name="Abhi";

    // public getter method
    public String getName()
    {
        return name;
    }

    // public setter method
    public void setName(String name) 
    {
        this.name = name;
    }
}

 class Oops_Encapsulation {
    public static void main(String[] args) 
    {
        Student s = new Student();

        
        s.setName("Manu");
        System.out.println(s.getName());
    }
}
