import java.util.List;

public class Main {
    public static void main(String[] args) {

        Move punch = new Move("Punch", 10);
        Move kick = new Move("Kick", 12);

        Creature player = new Creature(
                "Player",
                100,
                15,
                5,
                List.of(punch, kick)
        );

        Creature npc = new Creature(
                "NPC",
                100,
                12,
                4,
                List.of(punch, kick)
        );

        Battle battle = new Battle();
        battle.fight(player, npc);
    }
}
