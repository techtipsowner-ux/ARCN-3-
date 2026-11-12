public class Warrior extends Combatant implements Special {

    public Warrior(String name, int hp, int armor) {
        super(name, hp, armor); // hand shared fields UP to the parent

    }

    @Override
    public String attack() {
        return getname() + "Swings his sword";
    }

    @Override
    public String useSpecialMove() {
        return getname() + " swings a bit better!";
    }
    public String toCsv() {
        return "Warrior," + getname() + "," + getHp() + "," + getArmor();
    }



}
