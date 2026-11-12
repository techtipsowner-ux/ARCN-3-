public class Archer extends Combatant implements Special {
    private int arrows;

    public Archer(String name, int hp, int arrows, int armor) {
        super(name, hp, armor); // hand shared fields UP to the parent
        this.arrows = arrows;
    }

    @Override
    public String attack() {
        return getname() + " shoots his bow";
    }

    @Override
    public String useSpecialMove() {
        return getname() +
                " Shoots a deadly arrow!";
    }
    public String toCsv() {
        return "Archer," + getname() + "," + getHp() + ", " + getArmor();


    }

}

