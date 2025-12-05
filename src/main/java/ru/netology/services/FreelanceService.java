package ru.netology.services;

public class FreelanceService {

    public int calculate(int income, int expenses, int threshold) {
        int money = 0;
        int vacationMonths = 0;

        for (int month = 1; month <= 12; month++) {

            if (money >= threshold) {
                vacationMonths++;
                money -= expenses;      // обязательные траты
                money -= money / 3;     // расходы на отдых
            } else {
                money += income;        // доход от работы
                money -= expenses;      // обязательные траты
            }
        }

        return vacationMonths;
    }
}