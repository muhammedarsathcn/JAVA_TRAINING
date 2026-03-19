package items;

import characters.GameCharacter;
import interfaces.Consumable;


/**
 * an items which is consumable by the game characters to increase the base attack power
 *
 */
public class PowerElixir implements Consumable {

    private static final int powerBoost = 20;


    /**
     * it is used to consume this power elixir by the game characters
     *
     * @param character that consuming the power elixir
     *
     */

    @Override
    public void consume(GameCharacter character) {
        System.out.println(character.name + "'s baseAttack Power increased by " + powerBoost);
        character.baseAttackPower += powerBoost;
    }
}
