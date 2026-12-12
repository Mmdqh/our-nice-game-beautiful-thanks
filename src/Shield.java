public class Shield extends Move {

  public Shield(String name, int energyCost) {
    super("Shield", Constants.SHIELD_COST);
  }

  @Override
  protected void applyEffect(Robot user, Robot opponent) {
      user.activateShield();
    }

}
