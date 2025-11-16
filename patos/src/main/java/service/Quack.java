package service;

@lombok.ToString
public class Quack implements SoundBehavior {

    public Quack() {
    }

    @Override
    public void MakeSound() {
        System.out.println("Quack");
    }
}
