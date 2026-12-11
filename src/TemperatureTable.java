public class TemperatureTable {
    public static void main(String[] args) {
        System.out.printf("%8s %11s%n", "Celsius", "Fahrenheit");
        for (int celsius = 0; celsius <= 100; celsius += 5) {
            System.out.printf("%8d %11.1f%n", celsius, celsius * 9.0 / 5 + 32);
        }
    }
}
