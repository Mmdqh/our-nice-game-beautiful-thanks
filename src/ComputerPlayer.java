import java.util.ArrayList;
import java.util.List;

public class ComputerPlayer extends Player {

    public ComputerPlayer(String name) {
        super(name);
    }

    public Move chooseMove(Player opponent) {
        Robot me = getRobot();
        Robot opp = opponent.getRobot();

        Move attack = new Attack("Attack", Constants.ATTACK_COST);
        Move shield = new Shield("Shield", Constants.SHIELD_COST);
        Move repair = new Repair("Repair", Constants.REPAIR_COST);
        Move recharge = new Recharge("Recharge", Constants.RECHARGE_COST);

       
        if (attack.isAvailable(me)) {
            int dmg = opp.isShielded() ? Constants.SHIELDED_ATTACK_DAMAGE
                                       : Constants.ATTACK_DAMAGE;
            if (opp.getHealth() <= dmg) {
                return attack;
            }
        }

        
        if (me.getHealth() <= 10 && repair.isAvailable(me)) {
            return repair;
        }

        
        if (me.getEnergy() < 3 && recharge.isAvailable(me)) {
            return recharge;
        }

        
        List<Move> available = new ArrayList<>();
        Move[] all = { attack, shield, repair, recharge };
        for (Move m : all) {
            if (m.isAvailable(me)) {
                available.add(m);
            }
        }
        return RandomSelector.pick(available);
    }
}