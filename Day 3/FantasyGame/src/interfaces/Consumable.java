package interfaces;

import characters.GameCharacter;


/**
 * Items which all are implements this interface are eligible for consuming by the characters
 *
 */
public interface Consumable {


    /**
     * it is used to consume the consumable items
     *
     * @param character is the character which consumed the item
     *
     */
    void consume(GameCharacter character);
}
