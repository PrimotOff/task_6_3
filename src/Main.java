import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Введите x:");
        double x;

        while (true) {
            if (console.hasNextDouble()) {
                x = console.nextDouble();
                if (Math.abs(x) >= 1) {
                    System.out.println("Модуль x должен быть меньше 1");
                    continue;
                }
                break;
            } else {
                System.out.println("Введите x:");
                console.next();
            }
        }
        int n;
        System.out.println("Введите n:");
        while (true) {
            if (console.hasNextInt()) {
                n = console.nextInt();
                if (n < 1 || n > 30) {
                    System.out.println("n должно быть не меньше 1 и не больше 30");
                    continue;
                }
                break;
            } else {
                System.out.println("Введите n:");
                console.next();
            }
        }
        double epsylon;
        System.out.println("Введите e:");
        while (true) {
            if (console.hasNextDouble()) {
                epsylon = console.nextDouble();
                if (epsylon < Math.pow(10, -8) || epsylon > 0.1) {
                    System.out.printf("e должна быть не меньше %.8f и не больше %.1f%n", Math.pow(10, -8), 0.1);
                    continue;
                }
                break;
            } else {
                System.out.println("Введите e:");
                console.next();
            }
        }

        System.out.printf("%15.12f - точное значение функции%n",
                Math.sqrt(1 + x));
        double[] resultN = summa(x, n, 0);

        System.out.printf("%15.12f - сумма слагаемых при n = %d%n",
                resultN[0], n);

        double[] result = summa(x, Integer.MAX_VALUE, epsylon);

        System.out.printf("%15.12f - сумма слагаемых |x[i]| > %s, их кол-во - %d%n",
                result[0], epsylon, (int) result[1]);

        double[] result10 = summa(x, Integer.MAX_VALUE, epsylon / 10);

        System.out.printf("%15.12f - сумма слагаемых |x[i]| > %s, их кол-во - %d%n",
                result10[0], epsylon / 10, (int) result10[1]);
    }
    public static double[] summa(double x, int n, double epsylon) {
        double sum = 0;
        double element = 1;
        int i = 0;

        while (i < n && Math.abs(element) > epsylon) {
            sum += element;
            i++;

            element *= (0.5 - (i - 1)) / i * x;
        }

        return new double[]{sum, i};
    }
}