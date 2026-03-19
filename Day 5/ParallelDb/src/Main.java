import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CompletableFuture;

class Main {
    private static String url = "jdbc:postgresql://localhost:5432/Task2";
    private static final String username = "muhammedarasathcn";
    private static final String password = "@ars21";

    static void main() {
        Scanner scanner = new Scanner(System.in);

        int userId = scanner.nextInt();

        CompletableFuture<String> nameTask = CompletableFuture.supplyAsync(()-> {
            try {
                return fetchName(userId);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });

        CompletableFuture<List<Integer>> marksTask = CompletableFuture.supplyAsync(()->{
            try{
                return fetchMarks(userId);
            }catch (SQLException e){
                throw new RuntimeException(e);
            }
        });


        CompletableFuture<double[]> attendenceTask = CompletableFuture.supplyAsync(()->{
            try{
                return fetchAttendence(userId);
            }catch (SQLException e){
                throw new RuntimeException(e);
            }
        });


        CompletableFuture<Void>combinedTask = CompletableFuture.allOf(nameTask, marksTask, attendenceTask);

        try{
            combinedTask.get();
            String name = nameTask.get();
            List<Integer> marks = marksTask.get();
            double[] attendanceData = attendenceTask.get();

            if(name == null){
                System.out.println("No student Found in this id");
                return;
            }

            int maxScore = marks.stream().mapToInt(Integer::intValue).max().orElse(0);

            double avgScore = marks.stream().mapToInt(Integer::intValue).average().orElse(0.0);

            double attendedCount = attendanceData[0];
            double total = attendanceData[1];

            double attendancePercentage = (total == 0) ? 0 : (attendedCount/total)  * 100;
            String eligibility = (attendancePercentage > 40) ? "Healthy":"Bad";

            System.out.println("Student Report");
            System.out.println("Name: "+name);
            System.out.println("Highest score: "+maxScore);
            System.out.println("Average score: "+avgScore);
            System.out.println("Attendance Percentage: "+attendancePercentage+"%");
            System.out.println("Status: "+eligibility);
        }catch (Exception e){
            System.out.println("Operation Failed:"+e.getMessage());
        }


    }


    static String fetchName(int userId) throws SQLException {
        String query = "SELECT name FROM student_personal WHERE user_id = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password); PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) return resultSet.getString("name");
        } catch (SQLException e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
        return null;
    }

    ;


    static List<Integer> fetchMarks(int userId) throws SQLException {
        List<Integer> markList = new ArrayList<>();
        String query = "SELECT  marks FROM student_marks WHERE user_id = ?";
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {
            preparedStatement.setInt(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                markList.add(resultSet.getInt("marks"));
            }

        } catch (SQLException e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }

        return markList;
    }

    static double[] fetchAttendence (int userId) throws SQLException{
        String query = "SELECT attended_classes, total_classes FROM student_attendance WHERE user_id = ? ";
        try(Connection conn = DriverManager.getConnection(url, username, password);
            PreparedStatement preparedStatement = conn.prepareStatement(query)){
        preparedStatement.setInt(1, userId);
        ResultSet resultSet = preparedStatement.executeQuery();
        if(resultSet.next()){
            return new double[]{resultSet.getInt("attendance_classes"), resultSet.getInt("total_classes")};
        }
        return new double[]{0, 0};
        }catch (SQLException e){
            System.out.println("Operation Failed: "+e.getMessage());

        }
        return null;
    }
}