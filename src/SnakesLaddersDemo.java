import entity.Game;
import entity.game.*;
import entity.player.Player;
import enums.game.GameStatus;

import java.util.ArrayList;
import java.util.List;

public class SnakesLaddersDemo {
    public static void main(String[] args) {
        List<BoardEntity> entities = List.of(
                new Snake(17,7),
                new Snake(98,80),
                new Ladder(35, 56),
                new Ladder(70,87)
        );
        Dice dice = new Dice(6);

        Board board = new Board(100, entities, dice);
        List<Player> players = new ArrayList<>();
        players.add(new Player("M1"));
        players.add(new Player("M2"));
        players.add(new Player("M3"));

        Game game = new Game(players, board);
        game.play();
    }
}
