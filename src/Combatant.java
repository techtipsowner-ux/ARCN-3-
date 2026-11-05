public abstract class Combatant {
    protected int hp; // children can touch this
    private String name;
    public abstract String attack();

    public Combatant(String name, int hp) {
        this.hp = hp;
        this.name = name;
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
