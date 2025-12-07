package ru.netology.services;

public class FreelancerService {
    public int calculate(int income, int expenses, int threshold) {
        int money = 0;
        int vacationMonths = 0;

        for (int month = 1; month <= 12; month++) {

            if (money >= threshold) {
                vacationMonths++;
                money -= expenses;
                money -= money / 3;
            } else {
                money += income;
                money -= expenses;
            }
        }

        return vacationMonths;
    }
}