package Tic_Tac_Toe;

import java.util.Scanner;

public class Player {
    private String name;
    private char symbol;

    Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }
    public String getName() {
        return name;
    }
    public char getSymbol() {
        return symbol;
    }
    public int chooseMove(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Player "+name+" choose move between 1 to9 ");
        return  sc.nextInt();
    }
}
