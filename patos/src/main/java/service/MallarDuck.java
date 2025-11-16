package service;

@lombok.ToString
public class MallarDuck extends Duck {

    public MallarDuck() {
        flyBehavior = new FlyWithWings();
        soundBehavior= new Quack();
    }

    @Override
    public void display() {
        System.out.println("hola, soy un pato mallard quack");
    }

    @Override
    public void PerformFly() {
        System.out.println("hola, estoy volando como un mallard");
        flyBehavior.fly();
    }


    @Override
    public String toString() {
        return "MallarDuck{}";
    }
}
