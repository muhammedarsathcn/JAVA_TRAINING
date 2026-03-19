package devices;


/**
 * this is a smart light which implements the basic features of the device
 *
 */
public class SmartLight implements Device {


    /**
     * this is to get the name of the smart light
     *
     * @return name of the device
     *
     */
    @Override
    public String getName() {
        return "Smart Light";
    }


    /**
     *
     * this is to turn off the smart light
     */

    @Override
    public void turnOff() {
        System.out.println("Smart light is turned off...");
    }

    /**
     * this is to turn on the smart light
     *
     */
    @Override
    public void turnOn() {
        System.out.println("Smart light is turned on...");
    }
}
