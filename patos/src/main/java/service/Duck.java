package service;

@lombok.ToString
public abstract class Duck {

    protected FlyBehavior flyBehavior;
    protected SoundBehavior soundBehavior;

    public Duck() {
    }

    public void Nadar() {
        System.out.println("puedo nadar incluso flotar");
    }

    public abstract void display();

    public void PerformFly() {
        flyBehavior.fly();

    }

    public void PerformSound() {
        soundBehavior.MakeSound();
    }

}


