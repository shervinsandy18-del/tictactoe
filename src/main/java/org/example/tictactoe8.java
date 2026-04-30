package org.example;
public class tictactoe8 {
        static boolean isHumanTurn = true;
        static boolean gameOver = false;
        public static void main(String[] args) {
            while (!gameOver) {
                if (isHumanTurn) {
                    System.out.println("Human's Turn");
                } else {
                    System.out.println("Computer's Turn");
                }
                isHumanTurn = !isHumanTurn;
                gameOver = checkGameOver();
            }
            System.out.println("Game Over!");
        }
        static boolean checkGameOver() {
            return false;
        }
    }

