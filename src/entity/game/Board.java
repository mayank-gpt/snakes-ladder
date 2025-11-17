package entity.game;

import entity.player.Player;
import enums.game.GameStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Board {
    int total;
    Map<Integer, Integer> entities;
    Dice dice;

    public Board(int total, List<BoardEntity> boardEntityList, Dice dice) {
        this.total = total;
        initializeEntities(boardEntityList);
        this.dice = dice;
    }

    void initializeEntities(List<BoardEntity> boardEntityList) {
        entities = new HashMap<Integer, Integer>();
        for (BoardEntity boardEntity : boardEntityList) {
            if(entities.containsKey(boardEntity.getStart()))
                throw new IllegalArgumentException("BoardEntity already exists. " +
                        "Same block cant have both snake and ladder");
            entities.put(boardEntity.getStart(), boardEntity.getEnd());

        }
    }

    public Dice getDice() {
        return dice;
    }

    public int getTotal() {
        return total;
    }

    public int  getSnakeOrLadder(int start) {
        return entities.getOrDefault(start, start);
    }
}
