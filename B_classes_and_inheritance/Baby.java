package B_classes_and_inheritance;

public class Baby extends Person{
    @Override
    public void greet(){
        System.out.println("hello, my name is {name}, and i am a baby");
    }
    @Override
    public void drawMe(){
        System.out.println("👶");
    }
    @Override
    public void bedtime(){
        System.out.println("goo goo gaa gaa");
    }
}
