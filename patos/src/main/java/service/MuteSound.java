package service;

public class MuteSound implements SoundBehavior {

    public MuteSound() {
    }

    @Override
    public String toString() {
        return "MuteSound{}";
    }

    @Override
    public void MakeSound() {
        System.out.println("<<mute>>");
    }
}
