package org.org.productStar;

import java.util.ArrayList;
import java.util.List;

public class DifferentiatedCalculatorWithDiscount implements IDiscount {
    private double principal;
    private double annualInterestRate;
    private double downPayment;
    private int years;
    private List<Payment> payments;

    @Override
    public void setDiscount(double downPayment) {  // задаем первоначальный взнос
        if (downPayment < 0) {
            throw new IllegalArgumentException("Первоначальный взнос не может быть отрицательным");
        }
        this.downPayment = downPayment;
    }

    @Override
    public void setPrincipal(double principal) { this.principal = principal - downPayment; }

    @Override
    public void setAnnualInterestRate(double annualInterestRate) { this.annualInterestRate = annualInterestRate; }

    @Override
    public void setYears(int years) { this.years = years; }

    @Override
    public void calculatePayments() {
        double monthlyRate = annualInterestRate / 12 / 100;
        double restOfDebt = principal;
        payments = new ArrayList<>();

        for (int month = 1; month <= years * 12; month++) {
            double principalPayment = principal / (years * 12);
            double interestPayment = restOfDebt * monthlyRate;
            restOfDebt -= principalPayment;

            payments.add(new Payment(month, principalPayment, interestPayment));
        }
    }

    @Override
    public double getTotalPayment() {
        return payments.stream().mapToDouble(Payment::getTotalPayment).sum();
    }

    @Override
    public double getTotalInterest() {
        return payments.stream().mapToDouble(Payment::getInterestPayment).sum();
    }

    @Override
    public List<Payment> getPaymentsSchedule() {
        return payments;
    }
}