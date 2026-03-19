package factory;

import devices.Device;
import devices.UnKnownDevice;
import devices.SmartLight;
import devices.SmartThermostat;

/**
 * this is the factory to create the valid smart home device
 * without exposing the actual device to the client using factory method
 */

public class FactoryDevice {

    /**
     * it is used to create the valid smart home device based on the user's need
     *
     * @param device is the device created
     *
     */
    public static Device deviceFactory(String device) {
        if (device.equalsIgnoreCase("Thermostat")) return new SmartThermostat();
        else if (device.equalsIgnoreCase("Smart light")) return new SmartLight();
        else return new UnKnownDevice();

    }
}
