import java.util.ArrayList;
import java.util.List;


public class ComputerPlayer extends Player {

    public ComputerPlayer(ٍString name, Robot robot) {
        super(name, robot);
    }

    public Move chooseMove(Player opponent){
        List<Move> allMoves = new ArrayList<>();
        allMoves.add(new Attack());
        allMoves.add(new Shield());
        allMoves.add(new Repair());
        allMoves.add(new Recharge());

        List<Move> availableMoves = new ArrayList<>();
        for(Move mv : allMoves){
            if(mv.isAvailable(this.getRobot, opponent.getRobot)){
                availableMoves.add(move);
            }

            return RandomSelector.pick(availableMoves);
        }
    }
}
