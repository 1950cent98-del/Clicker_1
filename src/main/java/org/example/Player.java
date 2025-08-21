package org.example;

public class Player {

    public static int coin =0;
    public static int lvl= 1;
    public static int ore = 0;
    public static int score = 0;


    public Player() {
    }


    public void getBalance(){
        System.out.println("Баланс: " + coin + "\n\n");

    }

    public void getOre() {
        System.out.println("Статистика:");
        System.out.println("Уровень: " + lvl + "\nРуда: " + ore + "\n\n");
    }
    public void getStats() {
        System.out.println("Статистика:");
        System.out.println("Монеты: " + coin + "\nУровень: " + lvl + "\nРуда: " + ore + "\n\n");
    }

    public void getScore() {
        System.out.println("Итог:");
        System.out.println("Счет: " + score + "\n\n");
        System.out.println("Игра окончена");
    }
}
