package Yaris;

import java.util.Random;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random =new Random();
        int randomNum = random.nextInt(5);
        int texmin;
        int score =0;
        for (int i=0;i<=3;i++){
            System.out.println("eded daxil edin:");
            texmin =scanner.nextInt();

            if (texmin==randomNum){
                if (i==1){
                   score=100;
                    System.out.println(score);
                } else if (i==2) {
                    score =70;
                    System.out.println(score);
                }
                else if (i==3){
                    score=50;
                    System.out.println(score);
                }
                else{
                    System.out.println(score);
                }
            }

        }

    }
}
