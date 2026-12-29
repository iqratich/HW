package module01;

import java.util.*;
import static java.lang.System.out;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.ROOT);
        try {
            if (args.length == 0) out.println("Номер задания (1–12)");
            int task = args.length == 0 ? input.nextInt() : Integer.parseInt(args[0]);
            run(task, input);
        } catch (NoSuchElementException | NumberFormatException e) {
            out.println("Ошибка ввода. Проверьте числа и количество параметров.");
        } catch (IllegalArgumentException e) {
            out.println("Ошибка: " + e.getMessage());
        }
    }

    static void run(int task, Scanner in) {
        switch (task) {
            case 1 -> out.println("""
                    “Your time is limited,
                        so don’t waste it
                            living someone else’s life”
                                Steve Jobs""");
            case 2 -> {
                out.println("Число и процент");
                out.println(in.nextBigDecimal().multiply(in.nextBigDecimal())
                        .movePointLeft(2).stripTrailingZeros().toPlainString());
            }
            case 3 -> {
                out.println("Три цифры через пробел");
                int number = 0;
                for (int i = 0; i < 3; i++) {
                    String digit = in.next();
                    if (!digit.matches("[0-9]")) throw new IllegalArgumentException("Ожидалась цифра");
                    number = number * 10 + Integer.parseInt(digit);
                }
                out.println(number);
            }
            case 4 -> {
                out.println("Шестизначное число");
                String s = in.next();
                if (!s.matches("[1-9][0-9]{5}")) throw new IllegalArgumentException("Нужно шесть цифр без ведущего нуля");
                out.println("" + s.charAt(5) + s.charAt(4) + s.substring(2, 4) + s.charAt(1) + s.charAt(0));
            }
            case 5 -> {
                out.println("Номер месяца");
                out.println(switch (in.nextInt()) {
                    case 12, 1, 2 -> "Winter";
                    case 3, 4, 5 -> "Spring";
                    case 6, 7, 8 -> "Summer";
                    case 9, 10, 11 -> "Autumn";
                    default -> throw new IllegalArgumentException("Месяц от 1 до 12");
                });
            }
            case 6 -> {
                out.println("Метры и единица (1 — мили, 2 — дюймы, 3 — ярды)");
                double meters = in.nextDouble();
                double unit = switch (in.nextInt()) {
                    case 1 -> 1609.344;
                    case 2 -> 0.0254;
                    case 3 -> 0.9144;
                    default -> throw new IllegalArgumentException("Неизвестная единица");
                };
                out.println(meters / unit);
            }
            case 7, 8 -> {
                out.println("Две границы диапазона");
                int a = in.nextInt(), b = in.nextInt();
                long low = Math.min(a, b), high = Math.max(a, b);
                if (task == 7) {
                    for (long n = low | 1; n <= high; n += 2) out.print(n + " ");
                    out.println();
                } else {
                    for (long n = low; n <= high; n++) {
                        for (int i = 1; i <= 10; i++) out.printf("%d*%d = %d  ", n, i, n * i);
                        out.println();
                    }
                }
            }
            case 9, 10, 12 -> {
                int[] a = new Random().ints(20, -10, 11).toArray();
                out.println(Arrays.toString(a));
                if (task == 9) statistics(a);
                if (task == 10) split(a);
                if (task == 12) {
                    out.println("1 — по возрастанию, 2 — по убыванию");
                    sort(a, firstOption(in));
                    out.println(Arrays.toString(a));
                }
            }
            case 11 -> {
                out.println("Длина, направление (1 — горизонталь, 2 — вертикаль), символ");
                int length = in.nextInt();
                boolean horizontal = firstOption(in);
                String symbol = in.next();
                if (symbol.length() != 1) throw new IllegalArgumentException("Введите один символ");
                line(length, horizontal, symbol.charAt(0));
            }
            default -> throw new IllegalArgumentException("Нет такого задания");
        }
    }

    static boolean firstOption(Scanner in) {
        int option = in.nextInt();
        if (option != 1 && option != 2) throw new IllegalArgumentException("Введите 1 или 2");
        return option == 1;
    }

    static void statistics(int[] a) {
        int min = a[0], max = a[0], negative = 0, positive = 0, zeros = 0;
        for (int n : a) {
            min = Math.min(min, n);
            max = Math.max(max, n);
            if (n < 0) negative++;
            else if (n > 0) positive++;
            else zeros++;
        }
        out.printf("Минимум %d, максимум %d, отрицательных %d, положительных %d, нулей %d%n",
                min, max, negative, positive, zeros);
    }

    static void split(int[] a) {
        int[] even = Arrays.stream(a).filter(x -> x % 2 == 0).toArray();
        int[] odd = Arrays.stream(a).filter(x -> x % 2 != 0).toArray();
        int[] negative = Arrays.stream(a).filter(x -> x < 0).toArray();
        int[] positive = Arrays.stream(a).filter(x -> x > 0).toArray();
        out.println("Чётные " + Arrays.toString(even));
        out.println("Нечётные " + Arrays.toString(odd));
        out.println("Отрицательные " + Arrays.toString(negative));
        out.println("Положительные " + Arrays.toString(positive));
    }

    public static void line(int length, boolean horizontal, char symbol) {
        if (length < 0) throw new IllegalArgumentException("Отрицательная длина");
        for (int i = 0; i < length; i++) {
            if (horizontal) out.print(symbol);
            else out.println(symbol);
        }
        if (horizontal) out.println();
    }

    public static void sort(int[] a, boolean ascending) {
        Arrays.sort(a);
        if (!ascending) {
            for (int i = 0, j = a.length - 1; i < j; i++, j--) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
    }
}
