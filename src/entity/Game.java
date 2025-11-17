package entity;

import entity.game.Board;
import entity.game.Dice;
import entity.player.Player;
import enums.game.GameStatus;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Game {
    Queue<Player> players;
    Board board;
    GameStatus gameStatus;

    public Game(List<Player> players, Board board) {
        this.board = board;
        initialisePlayers(players);
        this.gameStatus = GameStatus.STARTED;
    }

    void initialisePlayers(List<Player> playerList) {
        if(playerList.size() < 2){
            throw new IllegalArgumentException("Player list must have at least 2 players");
        }
        players = new LinkedList<>();
        players.addAll(playerList);
    }

    public void play() {

        while(!players.isEmpty() && GameStatus.STARTED == gameStatus){
            Player player = players.poll();
            throwDiceOutcomes(player);
            players.offer(player);
        }

    }

    void throwDiceOutcomes( Player player) {
        Dice dice= this.board.getDice();
        int diceNum = dice.throwDice();

        if(player.getCurrentPosition() + diceNum ==  board.getTotal()) {
            System.out.println("Game won by:" + player.getName());
            gameStatus= GameStatus.COMPLETED;
            return;
        }

        if(player.getCurrentPosition() + diceNum >=  board.getTotal()) {
            System.out.println("No Action could be done by as game goes out :" + player.getName());
            return;
        }

        int diceUpdatedNum = board.getSnakeOrLadder(diceNum);

        System.out.println("Dice updated :" + diceUpdatedNum + " from:" + diceNum);

        int finalPosition = player.getCurrentPosition() + diceUpdatedNum;
        System.out.println("Final Position :" + finalPosition  + " for player:" + player.getName());
        player.setCurrentPosition(finalPosition);
    }
}
