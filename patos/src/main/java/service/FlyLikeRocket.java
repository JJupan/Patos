package service;

@lombok.ToString

public class FlyLikeRocket implements FlyBehavior {
    public FlyLikeRocket() {
    }


    @Override
    public void fly() {
        System.out.println("me disparo como un cohete");
    }

    @Override
    public String toString() {
        return "FlyLikeRocket{}";
    }
}