FileWriter writer = new FileWriter("save.txt");//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    ArrayList<Combatant> roster = new ArrayList<>();
    roster.add(new Warrior("Aragorn", 100, 10));
    roster.add(new Mage("Gandalf", 70, 30, 10));
    roster.add(new Archer("Legolas", 80, 40, 10));
    System.out.println(System.getProperty("user.dir"));

    for (Combatant c : roster) {
        System.out.println(c.attack());
        writer.write(c.toCsv() + "\n");
        // each runs ITS OWN attack
    }
    writer.close();



}

