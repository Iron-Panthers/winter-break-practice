package B_classes_and_inheritance;

public class Child extends Person{
    @Override
    public void greet(){
        System.out.println("hello, my name is {name}, and i am a child");
    }
    @Override
    public void drawMe(){
        System.out.println("👧");
    }
    @Override
    public void bedtime(){
        System.out.println("i have to sleep at 8 ☹️");
    }
}
