public abstract class Combatant {
    protected int hp; // children can touch this
    private String name;
    private int armor;
    public abstract String attack();
    public abstract String toCsv();

    public Combatant(String name, int hp, int armor) {
        this.hp = hp;
        this.name = name;
        this.armor = armor;
    }

    public int takeDamage(int damage) {
        int result;
        result = hp - damage;
        return result;
    }
    public String getname() {
        return name;
    }
    public int getHp() {
        return hp;
    }

    public int getArmor() {
        return armor;
    }

    // the promise — no body
    // shared concrete methods: takeDamage(int), getName(), toString()
    public interface Special {
        String useSpecialMove();
        // any signer must provide this
    }
//    public static void partyattack() {
//
//        for (Combatant c : roster) {
//            System.out.println(c.attack());
//        }
//    }




}
