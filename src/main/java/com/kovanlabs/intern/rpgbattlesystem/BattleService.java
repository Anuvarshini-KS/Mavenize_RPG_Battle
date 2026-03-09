package com.kovanlabs.intern.rpgbattlesystem;

public class BattleService {
    public void startBattle(Player p1, Player p2) {
        System.out.println("Battle Started between "
                + p1.getName() + " and " + p2.getName());

        int round = 1;

        while (p1.isAlive() && p2.isAlive()) {
            System.out.println("\nRound " + round);
            p1.attack(p2);
            System.out.println(p1.getName() + " attacks " + p2.getName() + " | " + p2.getName() + " Health: " + p2.getHealth());
            if (!p2.isAlive()) break;
            p2.attack(p1);
            System.out.println(p2.getName() + " attacks " + p1.getName() + " | " + p1.getName() + " Health: " + p1.getHealth());
            round++;
        }
        declareWinner(p1, p2);
    }

    private void declareWinner(Player p1, Player p2) {
        System.out.println("\n------ BATTLE RESULT ------");
        if (p1.isAlive()) {
            System.out.println(p1.getName() + " WINS!");
        } else {
            System.out.println(p2.getName() + " WINS!");
        }
    }
}
