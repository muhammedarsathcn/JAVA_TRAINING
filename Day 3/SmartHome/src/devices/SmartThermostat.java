package devices;

/**
 * it is a smart home device which implements the Device
 *
 */

public class SmartThermostat implements Device {


    /***
     * it is used to provide the name of the Thermostat
     * @return name of the device
     */
    @Override
    public String getName() {
        return "Smart Thermostat";
    }


    /**
     * it is used to turn off the Thermostat
     */
    @Override
    public void turnOff() {
        System.out.println("Smart Thermostat is turned off...");
    }

    /**
     * it is used to turn on the thermostat
     *
     */
    @Override
    public void turnOn() {
        System.out.println("Smart Thermostat is turned on...");
    }
}
