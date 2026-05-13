// Abstract class sebagai parent class semua agent
public abstract class Agent {

    protected String name;
    private int hp; // Encapsulation: hp dibuat private

    // Constructor
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    // Setter HP dengan validasi exception
    public void setHp(int hp) throws DeadAgentException {

        // Jika HP <= 0 maka agent dianggap mati
        if (hp <= 0) {

            // Throw custom exception
            throw new DeadAgentException(name + " telah tumbang!");
        }

        this.hp = hp;
    }

    // Method abstract
    public abstract void ultimateSkill();
}