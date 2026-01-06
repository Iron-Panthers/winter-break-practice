package B_classes_and_inheritance;

public abstract class Person {
    // TODO: Make it so that Person cannot be instantiated (hint: there is a special
    // keyword for this)
    private String name;
    private int age;
    private double height;// Stored in inches
    private double weight;// Stored in pounds
    private Jobs job;// this shouldn't work yet

    // TODO: Add an enum for the jobs
    public enum Jobs {
        FIREFIGHTER,
        TEACHER,
        CHEF,
        MUSICIAN,
        ACTOR,
        ENGINEER,
        ASTRONAUT
    }

    // TODO: Add a zero arg constructor (you can look this up)
    public Person() {}

    // TODO: Add a constructor that takes in all the fields (multi-arg constructor)

    public Person(String name, int age, double height, double weight, Jobs job) {
        this.name = name;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.job = job;
    }

    // TODO: Add a method that returns the BMI of the person (hint: BMI = weight /
    // height^2 * 703)

    public double bmiCalculator(double height, double weight) {
        return weight / (height * height) * 703;
    }

    // TODO: ENCAPSULATE ALL THE FIELDS - you can look this one up too
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public Jobs getJob() {
        return job;
    }

    public void setJob(Jobs job) {
        this.job = job;
    }

    // TODO: Add a toString method for the person (have fun with this one)
    public String toString() {
            return String.format("%s is %i, standing at %d inches and %d pounds, working as a(n) %j", name, age, height, weight, job);
    }
}
