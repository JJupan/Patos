package service;

@lombok.ToString

public class FlyNoWay implements FlyBehavior {
    public FlyNoWay() {
    }


    @Override
    public void fly() {
        System.out.println("no puede volar D:");
    }
}