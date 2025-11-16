package service;

@lombok.ToString
public class RedheadDuck extends Duck {

    public RedheadDuck() {
        flyBehavior = new FlyWithWings();
        soundBehavior = new Quack();
    }


    @Override
    public void display() {
        System.out.println("hola soy un pato de cabeza roja quack");
    }

    @Override
    public void PerformFly() {
        System.out.println("puedo volar :v y soy de los rojos");

    }

    @Override
    public String toString() {
        return "RedheadDuck{}";
    }
}
