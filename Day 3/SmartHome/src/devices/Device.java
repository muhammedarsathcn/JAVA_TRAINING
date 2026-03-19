package devices;

/**
 * it is the basic requirements for a device to be a smart home device
 *
 */
public interface Device {

    String getName();

    void turnOff();

    void turnOn();

}
