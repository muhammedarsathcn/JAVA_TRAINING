import java.sql.*;
import java.util.Scanner;

class Main {

    static boolean isExit = false;

     static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/Task2";
        String username = "muhammedarasathcn";
        String password = "@ars21";

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            Scanner scanner = new Scanner(System.in);

            while (!isExit) {
                System.out.println("\n1. Add Students | 2. Transfer | 3. Show Balance | 4. Exit");
                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> addStudents( connection);
                    case 2 -> handleTransfer( connection);
                    case 3 -> showBalance(connection);
                    case 4 -> handleExit();
                    default -> System.out.println("Enter valid choice");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database connection Error: " + e.getMessage());
        }
    }

    /**
     *function to add students
     * @param connection is the connection of the database
     */
    static void addStudents( Connection connection) {
        Scanner scanner = new Scanner(System.in);
        String insertSQL = "INSERT INTO students(name, balance) VALUES (?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
            for (int i = 1; i <= 2; i++) {
                System.out.print("Enter Name for Student " + i + ": ");
                String name = scanner.next();
                System.out.print("Enter Initial Balance: ");
                double balance = scanner.nextDouble();

                preparedStatement.setString(1, name);
                preparedStatement.setDouble(2, balance);
                preparedStatement.executeUpdate();
            }
            System.out.println("Students created successfully...");
        } catch (SQLException e) {
            System.out.println("Error adding students: " + e.getMessage());
        }
    }

    /**
     * function to transfer the amount
     * @param connection is the connection of the postgresql driver
     * @throws SQLException
     */
    static void handleTransfer( Connection connection) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Transfer From: "); String sender = scanner.next();
        System.out.print("Transfer To: "); String receiver = scanner.next();
        System.out.print("Amount: "); double amount = scanner.nextDouble();

        connection.setAutoCommit(false);

        try {
            if (amount <= 0) throw new SQLException("Amount must be > 0");

            double senderBalance = 0;
            try (PreparedStatement checkBal = connection.prepareStatement("SELECT balance FROM students WHERE name = ?")) {
                checkBal.setString(1, sender);
                ResultSet rs = checkBal.executeQuery();
                if (rs.next()) senderBalance = rs.getDouble("balance");
                else throw new SQLException("Sender not found.");
            }

            if (senderBalance < amount) throw new SQLException("Insufficient funds.");

            try (PreparedStatement withdraw = connection.prepareStatement("UPDATE students SET balance = balance - ? WHERE name = ?");
                 PreparedStatement deposit = connection.prepareStatement("UPDATE students SET balance = balance + ? WHERE name = ?")) {

                withdraw.setDouble(1, amount);
                withdraw.setString(2, sender);
                int r1 = withdraw.executeUpdate();

                deposit.setDouble(1, amount);
                deposit.setString(2, receiver);
                int r2 = deposit.executeUpdate();

                if (r1 == 0 || r2 == 0) throw new SQLException("Name error.");

                connection.commit();
                System.out.println("Transfer successful.");
            }
        } catch (SQLException e) {
            connection.rollback();
            System.out.println("Transaction Failed: " + e.getMessage());
        } finally {
            connection.setAutoCommit(true);
        }
    }

    /**
     * function to show the balance of the student
     * @param connection is the connection of the driver
     */
    static void showBalance(Connection connection) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the student name: ");
        String name = scanner.nextLine();
        try(
                PreparedStatement showBalance = connection.prepareStatement("SELECT * FROM students where name = ?")
                ){

            showBalance.setString(1, name);
            try(ResultSet resultSet = showBalance.executeQuery()){
                if(resultSet.next()){
                    String studentName = resultSet.getString("name");
                    Double balance = resultSet.getDouble("balance");
                    System.out.println("Student Record");
                    System.out.println("Name: " + studentName);
                    System.out.println("Balance: " + balance);

                }else {
                    System.out.println("No student found in this name");
                }

            }
        }catch (SQLException e){
            System.out.println("Something went wrong: "+e.getMessage());
        }
    }

    /**
     * function to terminate the process
     */
    static void handleExit() {
        isExit = true;
        System.out.println("Exiting...");
    }
}
