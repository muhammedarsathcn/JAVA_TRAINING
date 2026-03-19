package devices;

/**
 * this is used to handle null devices which is not  a device already
 *
 */
public class UnKnownDevice implements Device {

    /**
     * this is to get the name of the NullDevice
     *
     * @return unknown device
     *
     */
    @Override
    public String getName() {
        return "Unknown device";
    }


    /**
     *
     * this is to turn off the unknown device
     */
    @Override
    public void turnOff() {
        System.out.println("Cant turn off the unknown device...");
    }


    /**
     *
     * this is to turn on the unknown light
     */
    @Override
    public void turnOn() {
        System.out.println("Cant turn on the unknown device");
    }
}
