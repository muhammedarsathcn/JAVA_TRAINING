import devices.Device;
import factory.FactoryDevice;
import hub.SmartHub;
import security.SecuritySystem;


/**
 * entry level for the smart home
 */

class Main{
    static void main() {

        SmartHub homeSmartHub = SmartHub.getSmartHub();
        Device thermostat = FactoryDevice.deviceFactory("Thermostat");
        Device smartLight = FactoryDevice.deviceFactory("Smart light");
        Device smartFan = FactoryDevice.deviceFactory("Smart fan");
        homeSmartHub.addDevice(smartFan);
        homeSmartHub.addDevice(thermostat);
        homeSmartHub.addDevice(smartLight);


        thermostat.turnOn();
        thermostat.turnOff();

        smartLight.turnOn();
        smartLight.turnOff();

        smartFan.turnOn();
        homeSmartHub.showDevices();

        SecuritySystem homeSecurity = new SecuritySystem.SecuritySystemBuilder().addAlarm(true).addCameras(5).addNumberOfSensors(10).build();
        homeSecurity.showConfiguration();

        SecuritySystem homeSecurity2 = new SecuritySystem.SecuritySystemBuilder().addAlarm(false).addCameras(2).addNumberOfSensors(4).build();
        homeSecurity2.showConfiguration();




        homeSmartHub.turnOnAllDevices();
        homeSmartHub.turnOffAllDevices();

    }
}