package Yaris;

import java.util.Scanner;

public class GameLevel2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int result = 0;
        int score = 0;
        for (int i = 0; i <= 4; i++) {
            System.out.println("emeliyyat secin: 1.+ , 2.-, 3.* , 4./");
            int operator = scanner.nextInt();
            System.out.println("1ci ededi daxil edin :");
            int num1 = scanner.nextInt();
            System.out.println("2ci ededi daxil edin :");
            int num2 = scanner.nextInt();

            switch (operator) {
                case 1:
                    result = num1 + num2;
                    break;
                case 2:
                    result = num1 - num2;
                    break;
                case 3:
                    result = num1 * num2;
                    break;
                case 4:
                    result = num1 - num2;
                    break;
                default:
                    System.out.println("sehv secim");
                    i--;
                    continue;
            }

            System.out.println("cavabi texmin edin :");
            int texmin = scanner.nextInt();
            if (texmin == result) {
                score += 25;
                System.out.println("score =" + score);
            } else {
                System.out.println("score =" + score);
            }
        }

    }
}
