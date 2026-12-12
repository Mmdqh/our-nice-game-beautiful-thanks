public abstract class Player {
    
    private final String name;
    
    private final Robot robot;
    
    private Move latestMove;
  


    public Player(String name) {
        this.name = name;
        this.robot = new Robot();
    }

    public String getName() {
        return name;
    }

    public Robot getRobot() {
        return robot;
    }

    public Move getLatestMove() {
        return latestMove;
    }

    public void setLatestMove(Move latestMove) {
        this.latestMove = latestMove;
    }
}
