package interfaces;

import characters.GameCharacter;


/**
 * Every Game character which implements this interface have the ability to attack and defend
 *
 */
public interface Actionable {

    /**
     * it is used to attack the other game characters
     *
     * @param character that is being attacked
     *
     */
    void attack(GameCharacter character);

    /**
     * it is used to protect the character from the attacks of other characters
     *
     */
    void defend();
}
