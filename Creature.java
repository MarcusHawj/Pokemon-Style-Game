import java.util.List;

public class Creature {

    // Intialize the creature stats
    private String name;
    private int maxhp;
    private int hp;
    private int attack;
    private int defense;
    private List<Move> moves;

    public Creature(String name, int hp, int attack, int defense, List<Move> moves) { 
        this.name = name;
        this.maxhp = hp;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.moves = moves;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    public String getName() {return name; }
    public int getHp() { return hp; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public List<Move> getMoves() { return moves; }

    @Override
    public String toString() {
        return name + " HP: " + hp + "/" + maxhp;
    }

}