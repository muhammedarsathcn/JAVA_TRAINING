package characters;

import interfaces.Consumable;

/**
 * Represent a game Character called warrior in the fantasy game
 *
 */
public class Warrior extends GameCharacter {

    public Warrior(String name) {
        super(name, 120, 15);
    }

    /**
     * enables the warrior to consume items
     *
     * @param item which is consumed by the Warrior
     *
     */
    @Override
    public void useItem(Consumable item) {
        item.consume(this);
    }


    /**
     * used to attack the other game characters
     *
     * @param target the character which is being attacked by the Warrior
     *
     */
    @Override
    public void attack(GameCharacter target) {
        System.out.println(name + " attacks with sword...");
        target.takeDamage(baseAttackPower);
    }

    /**
     * defending from the attack of the other Game Characters by raising the shield
     *
     */
    @Override
    public void defend() {
        System.out.println(name + "rises shield to defend...");
    }
}
