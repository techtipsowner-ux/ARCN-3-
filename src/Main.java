// FileWriter writer = new FileWriter("save.txt");//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    FileWriter writer = null;
    try {
        writer = new FileWriter("save.txt");
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    ArrayList<Combatant> roster = new ArrayList<>();
    roster.add(new Warrior("Aragorn", 100, 10));
    roster.add(new Mage("Gandalf", 70, 30, 10));
    roster.add(new Archer("Legolas", 80, 40, 10));
    System.out.println(System.getProperty("user.dir"));

    for (Combatant c : roster) {
        System.out.println(c.attack());
        try {
            writer.write(c.toCsv() + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // each runs ITS OWN attack
    }
    try {
        writer.close();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }


}

