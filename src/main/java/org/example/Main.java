package org.example;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Clicker clicker = new Clicker();
        Player player = new Player();
        Shop shop = new Shop();
        System.out.println("Добро пожаловать в игру");
        System.out.println("Вам присвоен 1-ый уровень\n\n");

        while (true) {
            System.out.println("Для того чтобы начать добычу руды нажмите - c\nМагазин - s\nСтатистика - ss\nЗавершить игру - exit");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.nextLine();
            if (input.equals("exit")) {
                player.getScore();
                return;
            }
            if (input.equals("s")) {
            shop.Store();
            }
            if (input.equals("ss")) {
                player.getStats();
            }
            if (input.equals("c")) {
                clicker.ClickerGame();
            }

        }
    }
}