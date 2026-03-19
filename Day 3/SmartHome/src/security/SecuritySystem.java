package security;

public class SecuritySystem {

    private final boolean alarm;
    private final int numberOfCameras;
    private final int numberOfSensors;

    /**
     * private constructor to access the systemBuilder only through the securitySystem
     * @param builder
     */
    private SecuritySystem(SecuritySystemBuilder builder) {
        this.alarm = builder.alarm;
        this.numberOfCameras = builder.numberOfCameras;
        this.numberOfSensors = builder.numberOfSensors;
    }

    /**
     * function to show all the configuration for the system security
     */
    public void showConfiguration() {
        System.out.println("The system Security has alarm: " + alarm);
        System.out.println("The Security System has " + numberOfCameras + " cameras");
        System.out.println("The Security System has " + numberOfSensors + " sensors");
    }


    public static class SecuritySystemBuilder {

        private boolean alarm;
        private int numberOfCameras;
        private int numberOfSensors;

        public SecuritySystemBuilder() {

        }

        /**
         * function to add alarm configs
         * @param hasAlarm value from the user
         * @return the security system builder
         */
        public SecuritySystemBuilder addAlarm(boolean hasAlarm) {
            this.alarm = hasAlarm;
            return this;
        }


        /**
         * function to add camera configs
         * @param numberOfCameras value from the user
         * @return the security system builder
         */
        public SecuritySystemBuilder addCameras(int numberOfCameras) {
            this.numberOfCameras = numberOfCameras;
            return this;
        }


        /**
         * function to add sensors configs
         * @param numberOfSensors value from the user
         * @return the security system builder
         */
        public SecuritySystemBuilder addNumberOfSensors(int numberOfSensors) {
            this.numberOfSensors = numberOfSensors;
            return this;
        }


        /**
         * function to return the final build of the project
         * @return Object of the SecuritySystem
         */
        public SecuritySystem build() {
            return new SecuritySystem(this);
        }
    }
}
