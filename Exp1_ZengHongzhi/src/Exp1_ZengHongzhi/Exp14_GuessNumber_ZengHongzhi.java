package Exp1_ZengHongzhi;

import java.util.Random;
import java.util.Scanner;

public class Exp14_GuessNumber_ZengHongzhi {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int score = 0;
        int maxGuesses = 3;
        boolean gameRunning = true;

        while (gameRunning) {
            System.out.println("\n1. 开始");
            System.out.println("2. 退出");
            System.out.print("请选择(1/2): ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    int secretNumber = random.nextInt(100);
                    int guessCount = 0;
                    boolean correctGuess = false;

                    while (!correctGuess && guessCount < maxGuesses) {
                        System.out.print("请输入你猜的数：");
                        int guess = scanner.nextInt();
                        guessCount++;

                        if (guess < secretNumber) {
                            System.out.println("太小了");
                        } else if (guess > secretNumber) {
                            System.out.println("太大了");
                        }

                        if (guess == secretNumber) {
                            correctGuess = true;
                            score += (3 - guessCount);
                            System.out.println("你猜对了！");
                        }
                    }

                    if (!correctGuess) {
                        score -= 2;
                        System.out.println("游戏结束，正确答案是: " + secretNumber);
                    }

                    System.out.println("你的总得分: " + score);
                    System.out.println("1. 再来一次");
                    System.out.println("2. 退出");
                    System.out.print("请选择(1/2): ");
                    int playAgainChoice = scanner.nextInt();

                    if (playAgainChoice == 2) {
                        gameRunning = false;
                    }
                    break;
                case 2:
                    gameRunning = false;
                    break;
                default:
                    System.out.println("无效的选择，请重新输入。");
                    break;
            }
        }

        System.out.println("感谢参与游戏！");
        scanner.close();
    }
}
