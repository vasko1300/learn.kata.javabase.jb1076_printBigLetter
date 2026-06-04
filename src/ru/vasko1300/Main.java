package ru.vasko1300;

public class Main {
    static void main(String[] args) {
        int height= 3;
        printBigLetter(height);
    }
    public static void printBigLetter (int height){
        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= height; j++) {
                if (i == 1 || i == height) {
                    if (j < height) {
                        System.out.print(height);
                    } else {
                        System.out.println(height);
                    }
                } else if (j == 1) {
                    System.out.print(height);
                } else if (j == height) {
                    System.out.println(height);
                } else {
                    System.out.print(" ");
                }
            }
        }
    }
}
