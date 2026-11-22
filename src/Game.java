
import java.util.*;

public class Game {
    private Player human;
    private Player computer;
    private Player currentPlayer;
    private int turnCount;
    private GameStatus status;
    private Player winner;
    
    public Game () {
        status = GameStatus.NOT_STARTED;
        turnCount = 0;
    }
    
    public void startNewGame(String name) {
        human = new HumanPlayer(name);
        computer = new ComputerPlayer(ٍ);
        
        human.getRobot().reset();
        computer.getRobot().reset();
        
        List<Player> players = new ArrayList<>();
        players.add(human);
        players.add(computer);
        currentPlayer = RandomSelector.pick(players);
        
        turnCount = 0;
        winner = null;
        status = GameStatus.IN_PROGRESS;
    }
    
    private void switchTurn() {
        if (currentPlayer==human) {
            currentPlayer = computer;
        }
        else {
            currentPlayer = human;
        }
    }
    public int getCurrentRound() {
        return turnCount / 2+1;
    }
    public boolean isGameOver() {
        return status == GameStatus.FINISHED;
    }

    public Player getHuman() {
        return human;
    }

    public Player getComputer() {
        return computer;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getStatus() {
        return status;
    }

    public Player getWinner() {
        return winner;
    }
    // باقي الميثودات كملها هنا
    
    
}
    
          
    

