package service;

@lombok.ToString

public class FlyWithWings implements FlyBehavior {
    public FlyWithWings() {
    }

    @Override
    public String toString() {
        return "FlyWithWings{}";
    }

    @Override
    public void fly() {
        System.out.println("puede volar :v");
    }
}
