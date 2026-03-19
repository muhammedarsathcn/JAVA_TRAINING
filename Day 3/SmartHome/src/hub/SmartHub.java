package hub;

import devices.Device;
import devices.UnKnownDevice;
import java.util.ArrayList;
import java.util.List;

/**
 * this is the control hub to control all the devices in the house
 * only one hub for a house
 * achieved by using singleton
 *
 */
public class SmartHub {

    static SmartHub smartHub;

    List<Device> devices;

    private SmartHub() {
        devices = new ArrayList<>();
    }


    /**
     * this is used to generate the single hub for a house
     *
     */
    public static SmartHub getSmartHub() {
        if (smartHub == null) {
            smartHub = new SmartHub();
        }
        return smartHub;
    }


    /**
     * used to add new device in the smart home's list
     *
     * @param device which is newly added into the devices
     *
     */
    public void addDevice(Device device) {
        if (device instanceof UnKnownDevice) {
            System.out.println("Cannot add an unknown device ot the device list...");
        } else {
            devices.add(device);
            System.out.println("A new device is added " + device.getName());
        }

    }


    /**
     * to view all the smart devices in the smart hub
     *
     */
    public void showDevices() {
        for (Device device : devices) {
            System.out.println("Device name is :" + device.getName());
        }
    }


    /**
     * to turn on all the smart devices in the smart hub
     *
     */
    public void turnOnAllDevices(){
        for(Device device : devices){
            System.out.print("Device name is :"+device.getName()+" ");
            device.turnOn();
        }
    }


    /**
     * to turn off all the smart devices in the smart hub
     *
     */
    public void turnOffAllDevices(){
        for(Device device : devices){
            System.out.print("Device name is: "+device.getName()+" ");
            device.turnOff();
        }
    }

}
