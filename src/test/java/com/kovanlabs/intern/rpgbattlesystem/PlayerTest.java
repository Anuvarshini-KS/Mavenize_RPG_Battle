package com.kovanlabs.intern.rpgbattlesystem;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class PlayerTest {
    @Test
    void healthShouldNotGoBelowZero()
    {
      Player p1 = new Player("Warrior",50,100);
      Player p2 = new Player("Knight",10,40);
      p1.attack(p2);
      assertEquals(0,p2.getHealth(),"Health should not go below zero");
    }

}
