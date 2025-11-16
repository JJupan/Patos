package service;

@lombok.ToString
public class Squeak implements SoundBehavior {


    public Squeak() {
    }

    @Override
    public String toString() {
        return "Squeak{}";
    }

    @Override
    public void MakeSound() {
        System.out.println("Squeak");
    }

}



