public abstract class Move {
    
    private final String name;
    private final int energyCost;

    public Move(String name, int energyCost) {
        this.name = name;
        this.energyCost = energyCost;
    }

    public String getName() {
        return name;
    }

    public int getEnergyCost() {
        return energyCost;
    }

    public boolean isAvailable(Robot user) {
        return user.getEnergy() >= energyCost;
    }

    protected abstract void applyEffect(Robot user, Robot opponent);

}
