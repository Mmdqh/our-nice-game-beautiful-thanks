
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
        computer = new ComputerPlayer("Computer");
        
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
    public List<Move> getAvailableMoves(Player p) {
        List<Move> availableMoves = new ArrayList<>();
        if (p == null) {
            return availableMoves;
        }

        Robot userRobot = p.getRobot();

        List<Move> allMoves = new ArrayList<>();
        allMoves.add(new Attack("Attack", Constants.ATTACK_COST));
        allMoves.add(new Shield("Shield", Constants.SHIELD_COST));
        allMoves.add(new Repair("Repair", Constants.REPAIR_COST));
        allMoves.add(new Recharge("Recharge", Constants.RECHARGE_COST));

        for (Move move : allMoves) {
            if (move.isAvailable(userRobot)) {
                availableMoves.add(move);
            }
        }

        return availableMoves;
    }
    public void performMove(Player p, Move m) throws InvalidMoveException {
        if (status != GameStatus.IN_PROGRESS) {
            throw new InvalidMoveException("The game is not currently in progress.");
        }
        if (p == null || p != currentPlayer) {
            throw new InvalidMoveException("It is not this player's turn.");
        }
        if (m == null || !m.isAvailable(p.getRobot())) {
            throw new InvalidMoveException("The selected move is not available.");
        }

        Player opponent = (p == human) ? computer : human;
        Robot userRobot = p.getRobot();
        Robot oppRobot = opponent.getRobot();

        userRobot.spendEnergy(m.getEnergyCost());
        m.applyEffect(userRobot, oppRobot);

        oppRobot.expireShield();

        p.setLatestMove(m);
        turnCount++;

        checkGameEnd();
        if (!isGameOver()) {
            switchTurn();
        }
    }
    private void checkGameEnd() {
        if (human.getRobot().isDefeated()) {
            winner = computer;
            status = GameStatus.FINISHED;
        } else if (computer.getRobot().isDefeated()) {
            winner = human;
            status = GameStatus.FINISHED;
        } else if (turnCount >= Constants.MAX_TURNS) {
            int humanHealth = human.getRobot().getHealth();
            int computerHealth = computer.getRobot().getHealth();

            if (humanHealth > computerHealth) {
                winner = human;
            } else if (computerHealth > humanHealth) {
                winner = computer;
            } else {
                winner = null; 
            }
            status = GameStatus.FINISHED;
        }
    }
    
}
    
          
    

