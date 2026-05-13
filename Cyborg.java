// Subclass Cyborg
public class Cyborg extends Agent {

    // Constructor
    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    // Override abstract method
    @Override
    public void ultimateSkill() {
        System.out.println(name + ": Menembakkan Laser Plasma!");
    }
}