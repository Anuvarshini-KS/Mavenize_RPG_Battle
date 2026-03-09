package com.kovanlabs.intern.rpgbattlesystem;
import com.google.gson.Gson;

public class BattleArena {
    public static void main(String[] args) {
        Player player1 = new Player("Warrior", 15, 120);
        Player player2 = new Player("Knight", 12, 100);
        BattleService battleService = new BattleService();
        battleService.startBattle(player1, player2);
        Gson gson = new Gson();
        String player1Json = gson.toJson(player1);
        String player2Json = gson.toJson(player2);
        System.out.println("\n===== FINAL PLAYER STATES (JSON) =====");
        System.out.println(player1Json);
        System.out.println(player2Json);
    }
}
