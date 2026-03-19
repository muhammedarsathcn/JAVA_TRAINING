package characters;

import interfaces.Actionable;
import interfaces.Consumable;

/**
 * Represents a Character that can be Game character which implements Actionable interface
 *
 */
abstract public class GameCharacter implements Actionable {

    public String name;
    public int health;
    public int baseAttackPower;


    GameCharacter(String name, int health, int baseAttackPower) {
        this.name = name;
        this.health = health;
        this.baseAttackPower = baseAttackPower;
    }

    /**
     * Reduces the health of the targeted character
     *
     * @param amount which affects the health of the targeted character
     *
     */
   public void takeDamage(int amount) {

        health -= amount;
        System.out.println(name + " takes " + amount + " damage. Current Health: " + health);
    }

    /**
     * Increases the health of the character
     *
     * @param amount which increases the health of the target
     *
     */
    public void heal(int amount) {
        health += amount;
        System.out.println(name + " heals " + amount + " health. Health: " + health);
    }


    /**
     * it allows the character to use consumable items
     *
     */
    abstract void useItem(Consumable item);

}
