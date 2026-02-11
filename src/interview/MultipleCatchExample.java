package interview;

public class MultipleCatchExample {

    public static void main(String[] args) {

        try {
            String text = null;
            System.out.println(text.length()); // вызовет NullPointerException

            int result = 10 / 0; // вызовет ArithmeticException

        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Произошло исключение: " + e.getClass().getSimpleName());
        }

        System.out.println("Программа продолжила работу.");
    }
}
