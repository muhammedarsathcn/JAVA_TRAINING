package characters;

import interfaces.Consumable;


/**
 * character that represent as mage in the fantasy game
 *
 */
public class Mage extends GameCharacter {

    public Mage(String name) {
        super(name, 80, 25);
    }

    /**
     * enables the Mage to consume the consumable items
     *
     * @param item that item consumed by the mage
     *
     */
    @Override
    public void useItem(Consumable item) {
        item.consume(this);
    }

    /**
     * attacking the opponent target by fireball
     *
     * @param target which is being attacked by the Mage
     *
     */
    @Override
    public void attack(GameCharacter target) {
        System.out.println(name + " casts a fireball...");
        target.takeDamage(baseAttackPower);
    }


    /**
     * defending from the attack of the other Game Characters by using Magic spell
     *
     */

    @Override
    public void defend() {
        System.out.println(name + "Create a magic spell...");
    }
}
