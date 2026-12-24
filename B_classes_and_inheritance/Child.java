package B_classes_and_inheritance;

public class Child extends Person{
   
    @Override
    public void greet(){
        System.out.println("hi my name is" + name + "i am a child");
    }

    @Override
    public void eat(){
        System.out.println("yummy");
    }

    @Override
    public void sleep(){
        System.out.println("slept");
    }
}
