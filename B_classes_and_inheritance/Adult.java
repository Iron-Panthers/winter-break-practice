package B_classes_and_inheritance;


public class Adult extends Person{
    @Override
    public void greet(){
        System.out.println("hello, my name is {name}, and i am an adult");
    }
    @Override
    public void drawMe(){
        System.out.println("👩");
    }
    @Override
    public void bedtime(){
        System.out.println("sleep? hardly know em");
    }
}
