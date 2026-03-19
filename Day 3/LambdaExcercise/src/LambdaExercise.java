import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.*;
import java.util.stream.Collectors;

@FunctionalInterface
interface StringCombiner {
    String combine(String a, String b);
}

class LambdaExercise {

    static void main() {

        //list of string products
        List<String> products = Arrays.asList("Smartphone", "Socks", "TV", "Desk", "Headphones");



        //predicate function to filter the products which is starts with  s and length greater than 5 with returning a lamba func
        BiFunction<String, Integer, Predicate<String>> createFilterForString = (prefix, len) -> {
            return s -> s != null && (s.startsWith(prefix) && s.length() >= len);
        };

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the character: ");
        String character = sc.nextLine();
        System.out.print("Enter the length: ");
        int length = sc.nextInt();

        //predicate function to filter the products which is starts with  s and length greater than 5
        Predicate<String> filterString = (s -> s.startsWith(character) && s.length() >= length);

        Predicate<String> stringFilter = createFilterForString.apply(character, length);
        List<String> answer = products.stream().filter(stringFilter).toList();
        List<String> withOutAnswer = products.stream().filter(filterString).toList();
        System.out.println(withOutAnswer);
        System.out.println(answer);

        //list of USD prices
        List<Double> pricesUSD = Arrays.asList(9.99, 25.50, 100.0, 4.99);

        //function to change the USD -> EUR
        Function<Double, Double> UsdToEur = (usd) -> (usd * 0.93);
        System.out.println("\nPrices in EUR:");
        for (double price : pricesUSD) {
            System.out.println(UsdToEur.apply(price));
        }

        //list of employees
        List<String> employees = Arrays.asList("Alice", "Bob", "Charlie", "David");

        //consumer to consume the employees and print it in the format of EMPLOYEE: employeeName(uppercase)
        Consumer<String> employeeprinter = (s) -> {
            System.out.println("EMPLOYEE :" + s.toUpperCase());
        };
        System.out.println("\nEmployee Roaster: ");
        for (String employee : employees) {
            employeeprinter.accept(employee);
        }


        double min = 5.0;
        double max = 15.0;

        //supplier to supply random discount number between 5.0 to 15.0
        Supplier<Double> discountSupplier = () -> (Math.random() * (max - min) + min);
        System.out.println("\nGenerated Discount: ");
        System.out.println((int) Math.round(discountSupplier.get()));


        System.out.println("\nStringCombiner result: ");
        //custom functional interface for combining two strings with space between
        StringCombiner regularCombiner = (a, b) -> a + " " + b;

        //custom functional interface for combining two strings and second strings starts with uppercase
        StringCombiner shoutingCombiner = (a, b) -> a + " " + b.substring(0, 1).toUpperCase() + b.substring(1);

        System.out.println(regularCombiner.combine("Hello", "world"));
        System.out.println(shoutingCombiner.combine("Hello", "world"));

    }
}
