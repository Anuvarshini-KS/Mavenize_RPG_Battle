package com.kovanlabs.intern.rpgbattlesystem;

public class Player {

    private String Playername;
    private int attackPower;
    private int health;
    public Player(String Playername, int attackPower, int health) {
        this.Playername = Playername;
        this.attackPower = attackPower;
        this.health = health;
    }
    public void attack(Player enemy) {
        enemy.health -= this.attackPower;
        if (enemy.health < 0) {
            enemy.health = 0;
        }
    }
    public boolean isAlive() {
        return health > 0;
    }
    public String getName() {
        return Playername;
    }
    public int getAttackPower() {
        return attackPower;
    }
    public int getHealth() {
        return health;
    }
}
