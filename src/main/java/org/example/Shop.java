package org.example;
import java.util.Scanner;

public class Shop {

    public void Store() {

        Player player = new Player();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Для выхода нажмите - q");
        System.out.println("Для прверки баланса нажмите - b");
        System.out.println("Для продажи руды нажмите 1(1 руда = 3 монеты)");
        System.out.println("Для покупки улучшения нажмите 2");
        if (player.lvl == 1) {
            System.out.println("Улучшение стоит 100 монет");
        }
        if (player.lvl == 2) {
                System.out.println("Улучшение стоит 500 монет");
            }

        if (player.lvl == 3) {
            System.out.println("У вас максимальный уровень улучшения!");
        }


        while (true) {
            try {
                String input = scanner.nextLine();
                if (input.equals("1")) {
                    if (player.ore < 1) {
                        System.out.println("У вас нет руды!\n");
                        continue;
                    }
                    player.coin = player.coin + (player.ore * 3);
                    System.out.println("Руда продана!\n");
                }
                if (input.equals("b")) {
                    player.getBalance();
                }
                if (input.equals("q")) {
                    return;
                }
                if (input.equals("2")) {
                    if (player.lvl == 1)
                        if (player.coin >= 100) {
                            player.coin -= 100;
                            Player.lvl = 2;
                            System.out.println("Улучшение куплено!\n");
                            continue;
                        }
                    if (player.coin < 100) {
                        System.out.println("Недостаточно средств!\n");
                        continue;
                    }
                    if (player.lvl == 2)
                        if (player.coin >= 500) {
                            player.coin -= 500;
                            Player.lvl = 3;
                            System.out.println("Улучшение куплено!\n");
                            continue;

                        }
                    if (player.coin < 500) {
                        System.out.println("Недостаточно средств!\n");
                        continue;
                    }
                    if (player.lvl == 3) {
                        System.out.println("У вас максимальный уровень улучшения!\n");
                    }
                }

            }
            catch (Exception e) {
                System.out.println("Ошибка!\n");
            }
        }
    }
}
