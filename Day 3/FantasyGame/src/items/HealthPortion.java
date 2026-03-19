package items;

import characters.GameCharacter;
import interfaces.Consumable;


/**
 * item it is used to increase the health of a character
 *
 */
public class HealthPortion implements Consumable {

    private static final int healAmount = 30;

    /**
     * used to consume this health portion by a game character
     *
     * @param character which is consuming this health portion
     *
     */
    @Override
    public void consume(GameCharacter character) {
        System.out.println(character.name + " health healed by health portion");
        character.heal(healAmount);
    }
}
