package org.example;
import java.util.Scanner;
public class Clicker {

    Player player = new Player();

    public void ClickerGame() {
        System.out.println("Нажмите Enter для добычи руды");
        System.out.println("Для возврата - q\nСтатистика - ss\n\n");
        while (true) {
            try {
                Scanner scanner = new Scanner(System.in);
                String s = scanner.nextLine();
                if (s.equals("q")) {
                    System.out.println("Выход");
                    return;
                }
                if (s.equals("ss")) {
                    player.getOre();
                }
                if (s.equals("help")) {
                    System.out.println("Нажмите Enter для добычи руды");
                    System.out.println("Для возврата - q\nСтатистика - stats\n\n");
                }
                if (s.equals("")) {
                    if (player.lvl == 1) {
                        player.score +=1;
                        player.ore +=1;
                        System.out.println("Добыто 1 руды");
                    }
                    if (player.lvl == 2) {
                        player.score +=2;
                        player.ore +=2;
                        System.out.println("Добыто 2 руды");
                    }
                    if (player.lvl == 3) {
                        player.score +=3;
                        player.ore +=3;
                        System.out.println("Добыто 3 руды");
                    }
                }
            } catch (Exception e) {
                System.out.println("Ошибка");
            }
        }
    }
}
