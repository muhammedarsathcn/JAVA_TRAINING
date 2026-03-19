import characters.Mage;
import characters.Warrior;
import items.HealthPortion;
import items.PowerElixir;



/**
 * entry level for the fantasy game
 *
 */
class Main {
    static void main() {
        System.out.println("Game started...");
        Warrior warrior = new Warrior("Barbarian");
        Mage mage = new Mage("Wizard");

        HealthPortion healthPortion = new HealthPortion();
        PowerElixir powerElixir = new PowerElixir();


        warrior.attack(mage);


        mage.attack(warrior);

        warrior.attack(mage);
        mage.defend();

        mage.useItem(healthPortion);
        warrior.useItem(powerElixir);

    }
}