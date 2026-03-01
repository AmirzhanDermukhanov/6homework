package strategy;

import java.util.Scanner;

public class StrategyDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PaymentContext context = new PaymentContext();

        System.out.println("Выберите способ оплаты:");
        System.out.println("1 - Карта");
        System.out.println("2 - PayPal");
        System.out.println("3 - Криптовалюта");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Введите номер карты: ");
                context.setStrategy(new CreditCardPayment(scanner.nextLine()));
                break;
            case 2:
                System.out.print("Введите email: ");
                context.setStrategy(new PayPalPayment(scanner.nextLine()));
                break;
            case 3:
                System.out.print("Введите адрес кошелька: ");
                context.setStrategy(new CryptoPayment(scanner.nextLine()));
                break;
            default:
                System.out.println("Неверный выбор");
                return;
        }

        System.out.print("Введите сумму: ");
        double amount = scanner.nextDouble();

        context.executePayment(amount);
    }
}