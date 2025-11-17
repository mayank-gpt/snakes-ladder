package entity.game;

public class Ladder implements BoardEntity{

    int start;
    int end;

    public Ladder(int start, int end) {
        this.start = start;
        this.end = end;
        isValid(start, end);
    }

    @Override
    public void isValid(int start, int end) {
        if(start >=end)
            throw new IllegalArgumentException("Start should be greater than end");
    }

    @Override
    public int getStart() {
        return start;
    }
    @Override
    public int getEnd() {
        return end;
    }
}
