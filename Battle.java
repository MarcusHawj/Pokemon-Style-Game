import java.util.Scanner;

public class Battle {

    public void fight(Creature player, Creature enemy) {
        Scanner scanner = new Scanner(System.in);

        while (player.isAlive() && enemy.isAlive()) {

            System.out.println("\n" + player.getName() + " HP: " + player.getHp());
            System.out.println(enemy.getName() + " HP: " + enemy.getHp());

            System.out.println("\nChoose a move:");
            for (int i = 0; i < player.getMoves().size(); i++) {
                System.out.println((i + 1) + ". " + player.getMoves().get(i).getName());
            }

            int choice = scanner.nextInt() - 1;
            Move playerMove = player.getMoves().get(choice);

            int damageToEnemy = playerMove.getPower() + player.getAttack() - enemy.getDefense();
            if (damageToEnemy < 1) damageToEnemy = 1;

            enemy.takeDamage(damageToEnemy);
            System.out.println(player.getName() + " used " + playerMove.getName() + "!");

            if (!enemy.isAlive()) break;

            Move enemyMove = enemy.getMoves().get(0); // dumb AI for now
            int damageToPlayer = enemyMove.getPower() + enemy.getAttack() - player.getDefense();
            if (damageToPlayer < 1) damageToPlayer = 1;

            player.takeDamage(damageToPlayer);
            System.out.println(enemy.getName() + " used " + enemyMove.getName() + "!");
        }

        if (player.isAlive())
            System.out.println("\nYou win!");
        else
            System.out.println("\nYou lose!");
    }
}
