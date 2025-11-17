package entity.game;

public class Dice {
    int min =1;
    int max;

    public Dice(int max) {
        this.max = max;
    }

    public int throwDice() {
        return (int) (Math.random() * (max - min + 1)) + min;
    }
}
