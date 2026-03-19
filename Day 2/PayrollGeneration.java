import java.util.Scanner;


/**
 * Program to show the payroll for the employee
 *
 */
class Employee {
    String name;
    int serviceYears;
    private int minimumWages;
    private double netSalary;

    public String getName() {
        return name;
    }

    public int getServiceYears() {
        return serviceYears;
    }

    public int getMinimumWages() {
        return minimumWages;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    private double bonus;


    /**
     * function to check that name is not empty and null
     *
     * @param name as String
     *
     */
    void setName(String name) throws Exception {
        if (name == null || name.isEmpty()) throw new Exception("name cant be null");
        else this.name = name;
    }


    /**
     * function to set the service year with checking the value
     *
     * @param serviceYears as integer
     *
     */
    void setServiceYears(int serviceYears) throws Exception {
        if (serviceYears < 0) {
            throw new Exception("Enter non negative service years");
        } else this.serviceYears = serviceYears;
    }


    /**
     * function to set Minimum wages and default minimum wage is 10,000
     *
     * @param minimumWages as int
     *
     */
    void setMinimumWages(int minimumWages) throws Exception {
        if (minimumWages < 10000) throw new Exception("Minimum wages should be more than 10000");
        else this.minimumWages = minimumWages;
    }


    /**
     * To calculate the bonus
     */
    void calculateBonus() {
        if (serviceYears < 10) {
            bonus = minimumWages * 0.10;
        } else {
            bonus = minimumWages * 0.20;
        }
    }

    /**
     * To calculate the net salary
     */
    void calculateSalary() {
        double grossSalary = minimumWages + bonus;
        double taxDetection = grossSalary * 0.05;
        netSalary = grossSalary - taxDetection;
    }

    @Override
    public String toString() {
        return "Employee{" + "name= " + name + ", serviceYears=" + serviceYears + ", minimumWages=" + minimumWages + ", netSalary=" + netSalary + ", bonus=" + bonus + '}';
    }
}

class PayrollGeneration {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        /*
         * this loop executes until valid name entered by the user
         * */
        boolean validInput = false;
        Employee employee = new Employee();
        while (!validInput) {
            System.out.println("Enter the name: ");
            String name = scanner.nextLine();

            try {

                employee.setName(name);
                validInput = true;

            } catch (Exception e) {
                System.out.println("Enter valid name");

            }

        }

        /*
         * this loop executes until valid service year entered by the user
         *
         * */
        validInput = false;
        while (!validInput) {
            try {
                System.out.println("Enter the Service years: ");
                int serviceYears = scanner.nextInt();
                employee.setServiceYears(serviceYears);
                validInput = true;

            } catch (Exception e) {
                System.out.println("Enter non negative service years");
            }

        }


        /*
         * this loop executes until valid minimum wages entered by the user
         * */
        validInput = false;
        while (!validInput) {
            try {
                System.out.println("Enter the Minimum wages: ");
                int minWages = scanner.nextInt();
                employee.setMinimumWages(minWages);
                employee.calculateBonus();
                employee.calculateSalary();
                validInput = true;

            } catch (Exception e) {
                System.out.println("Enter Minimum wages more than 10000");
            }


        }


        displayEmployee(employee);

        scanner.close();
    }


    /**
     * To print the employee payroll
     *
     * @param employee as Employee
     *
     */
    static void displayEmployee(Employee employee) {
        System.out.println(" " + employee);
    }

}


