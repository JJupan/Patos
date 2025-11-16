package service;
@lombok.ToString

public class DecoyDuck extends Duck {
    public DecoyDuck() {
        flyBehavior = new FlyNoWay();
        soundBehavior = new MuteSound();
    }

    @Override
    public void display() {
        System.out.println("<<mute>>");
    }
}
