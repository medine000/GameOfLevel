package Yaris;

import java.util.Random;

public class GameLevel3 {
    public static void main(String[] args) {

        Random random = new Random();
        int score =0;
        int[] komp = new int[3];
        int[] user = new int[3];
        int kompCem = 0;
        int userCem = 0;
        for (int j = 0; j < 4; j++) {
            System.out.println("Komp:");
            for (int i = 0; i < komp.length; i++) {
                komp[i] = random.nextInt(6);
                kompCem += komp[i];

                System.out.print(komp[i] + ", ");

            }
            System.out.println();

            System.out.println("User:");
            for(int i = 0; i < user.length; i++){
                user[i] = random.nextInt(6);
                userCem += user[i];

                System.out.print(user[i] + ", ");
            }
            System.out.println();
            if (userCem>kompCem){
                score+=100;
                System.out.println("score:"+ score);
            } else if (kompCem == userCem) {
                score+=150;
                System.out.println("score " +score);
            } else{
                score = 0;
                System.out.println("score :"+score);
            }
            System.out.println("umumi netice :"+ score);

        }

    }

}
