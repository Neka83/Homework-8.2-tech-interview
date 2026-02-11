package interview;

public class MultipleCatchExample {

    public static void main(String[] args) {

        try {
            String text = null;
            System.out.println(text.length());

            int result = 10 / 0;

        } catch (NullPointerException | ArithmeticException e) {
            System.out.println("Произошло исключение: " + e.getClass().getSimpleName());
        }

        System.out.println("Программа продолжила работу.");
    }
}
