package service;
import lombok.ToString;

@ToString(callSuper = true)
public class ModelDuck extends Duck {

    public ModelDuck() {
        flyBehavior = new FlyLikeRocket();
        soundBehavior= new MuteSound();
    }

    @Override
    public void display() {
        System.out.println("<<mute>>");
    }

    @Override
    public void PerformFly() {
        System.out.println("me disparo como un cohete");
        flyBehavior.fly();

    }

    @Override
    public String toString() {
        return "ModelDuck{}";
    }
}
