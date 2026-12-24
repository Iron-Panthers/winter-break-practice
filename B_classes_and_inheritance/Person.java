package B_classes_and_inheritance;

public abstract class Person {
    
    public String name;
    public int age;
    public double height;// Stored in inches
    public double weight;// Stored in pounds
    public Jobs job;// this shouldn't work yet

    public enum Jobs{
        JAMES,
        ALTAN,
        TEACHER,
        DOCTOR,
        LAWYER
    }

    public Person(){

    }

    public Person(String name, int age, double height, double weight, Jobs job){
        this.name = name;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.job = job;
    }

    public double BMI(){
        return weight/(height * height) * 703;
    }

    public String getName(){
        return name;
    }

    public void setName(){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(){
        this.age = age;
    }

    public double getWeight(){
        return weight;
    }

    public void setWeight(){
        this.weight = weight;
    }

    public double getHeight(){
        return height;
    }

    public void setHeight(){
        this.height = height;
    }

    public Jobs getJob(){
        return job;
    }

    public void setJob(){
        this.job = job;
    }


    public String toString(){
        return "james owes me 8 diamond blocks";
    }

    public void greet(){
        System.out.println("hi my name is" + name);
    }

    public void eat(){
        System.out.println("yummy");
    }

    public void sleep(){
        System.out.println("slept");
    }

    // TODO: ENCAPSULATE ALL THE FIELDS - you can look this one up too

    // TODO: Add a toString method for the person (have fun with this one)
}
