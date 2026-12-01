package org.org.productStar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double principal;
        while (true) {
            System.out.println("Введите сумму долга:");
            if (scanner.hasNextDouble()) {
                principal = scanner.nextDouble();
                if (principal > 0) break;
                System.out.println("Ошибка: сумма должна быть больше нуля."); // если число меньше нуля
            } else {
                System.out.println("Ошибка: введите число."); // если, введено не число
                scanner.next();
            }
        }

        int years;
        while (true) {
            System.out.println("Введите срок кредита в годах:");
            if (scanner.hasNextInt()) {
                years = scanner.nextInt();
                if (years > 0) break;
                System.out.println("Ошибка: срок кредита быть больше нуля."); // если число меньше нуля
            } else {
                checkEntryNuber(); // если, введено не число
                // System.out.println("Ошибка: введите число."); // если, введено не число
                scanner.next();
            }
        }

        double annualInterestRate;
        while (true) {
            System.out.println("Введите процентную ставку:");
            if (scanner.hasNextDouble()) {
                annualInterestRate = scanner.nextDouble();
                if (annualInterestRate > 0) break;
                System.out.println("Ошибка: процентная ставка должна больше нуля."); // если число меньше нуля
            } else {
                checkEntryNuber(); // если, введено не число
                // System.out.println("Ошибка: введите число."); // если, введено не число
                scanner.next();
            }
        }

        int paymentType;
        while (true) {
            System.out.println("Выберите вид платежа (1 - аннуитетный, 2 - дифференцированный):");
            if (scanner.hasNextInt()) {
                paymentType = scanner.nextInt();
                if (paymentType == 1 || paymentType == 2) break;
                System.out.println("Ошибка: Вид платежа должне быть: 1 - аннуитетный или 2 - дифференцированный "); // если число меньше нуля
            } else {
                checkEntryNuber(); // если, введено не число
                // System.out.println("Ошибка: введите число."); // если, введено не число
                scanner.next();
            }
        }
        ICalculator calculator;

        double downPayment = 0;
        // ============  Обработка выбора аннуитентного калькулятора ==============
        if (paymentType == 1) {
            while (true) {
                System.out.println("Введите сумму первоначального взноса (0 — без взноса):");
                if (scanner.hasNextDouble()) {
                    downPayment = scanner.nextDouble();
                    if (downPayment >= 0 && downPayment < principal) break;
                    System.out.println("Ошибка: взнос должен быть не меньше нуля и меньше суммы долга.");
                } else {
                    checkEntryNuber();
                    scanner.next();
                }
            }
            // =======  Выбор обработки с первоначальным взносом аннуитентного калькулятора ===============
            if (downPayment > 0) {
                calculator = new AnnuityCalculatorWithDiscount();
                ((IDiscount) calculator).setDiscount(downPayment);   // задаем первоначальный взнос3
            } else {
                calculator = new AnnuityCalculator();                // взноса нет — обычный аннуитет
            }
        } else {
            // ============  Обработка выбора дифференцированного калькулятора ==============

            while (true) {
                System.out.println("Введите сумму первоначального взноса (0 — без взноса):");
                if (scanner.hasNextDouble()) {
                    downPayment = scanner.nextDouble();
                    if (downPayment >= 0 && downPayment < principal) break;
                    System.out.println("Ошибка: взнос должен быть не меньше нуля и меньше суммы долга.");
                } else {
                    checkEntryNuber();
                    scanner.next();
                }
            }
            // =======  Выбор обработки с первоначальным взносом дифференцированного калькулятора ===============
            if (downPayment > 0) {
                calculator = new DifferentiatedCalculatorWithDiscount();
                ((IDiscount) calculator).setDiscount(downPayment);   // задаем первоначальный взнос3
            } else {
                calculator = new DifferentiatedCalculator();                // взноса нет — обычный аннуитет
            }
        }



        calculator.setPrincipal(principal);
        calculator.setAnnualInterestRate(annualInterestRate);
        calculator.setYears(years);

        calculator.calculatePayments();

        printSchedule(calculator, principal, downPayment);

    }

    private static void printSchedule(ICalculator calculator, double principal, double downPayment) {
        System.out.println("График платежей:");
        for (Payment payment : calculator.getPaymentsSchedule()) {
            System.out.printf("Месяц: %d, Платеж по основному долгу: %.2f, Процентный платеж: %.2f, Общий платеж: %.2f%n",
                    payment.getMonth(), payment.getPrincipalPayment(), payment.getInterestPayment(), payment.getTotalPayment());
        }

        System.out.printf("Первоначальный взнос: %.2f%n", downPayment);
        System.out.printf("Сумма кредита (с учетом первоначального взноса): %.2f%n", principal - downPayment);
        System.out.printf("Общая сумма выплат: %.2f%n", calculator.getTotalPayment());
        System.out.printf("Общая сумма процентов: %.2f%n", calculator.getTotalInterest());
        System.out.printf("Общая сумма переплаты: %.2f%n", calculator.getTotalPayment() - principal + downPayment);
    }

    private static void checkEntryNuber() {
        System.out.println("Ошибка: введите число."); // если, введено не число
    }
}