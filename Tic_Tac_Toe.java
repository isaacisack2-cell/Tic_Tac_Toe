package com.isaac;

import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Tic_Tac_Toe {
    private static String[][] board = {{"1","2","3"},{"4","5","6"},{"7","8","9"}};
    public static Scanner kbd = new Scanner(System.in);
    public static String winner = null;
    public static boolean gameOver = false;
    private static String player = "X";
    public static String X;
    public static String O;
    public static Map<String,String> playerMap = new HashMap<>();

    public static void drawBoard() {
        System.out.println("+---+---+---+");
        for (String[] row : board) {
            for(String col : row) {
                System.out.printf("| %s ",col);
            }
            System.out.printf("|%n+---+---+---+%n");
        }
    }

    public static boolean isTie() {
        StringBuilder allCells = new StringBuilder();
        for(String[] row : board) {
            for(String cell : row) {
                allCells.append(cell);
            }
        }

        boolean hasDigit = allCells.toString().matches(".*\\d+.*");
        return !hasDigit;
    }

    public static void findWinner() {
        for(int row = 0 ; row < board.length ; row ++) {
            if(board[row][0].equalsIgnoreCase(board[row][1]) && board[row][1].equalsIgnoreCase(board[row][2])) {
                gameOver = true;
            }
        }

        for(int col = 0 ; col < board[0].length ; col ++) {
            if(board[0][col].equalsIgnoreCase(board[1][col]) && board[0][col].equalsIgnoreCase(board[2][col])) {
                gameOver = true;
            }
        }

        if(
            (board[0][0].equalsIgnoreCase(board[1][1]) && board[1][1].equalsIgnoreCase(board[2][2])) ||
            (board[0][2].equalsIgnoreCase(board[1][1]) && board[1][1].equalsIgnoreCase(board[2][0]))
        ) {
            gameOver = true;
        }

        if(isTie())
            gameOver = true;
    }

    public static void play(String pos) throws Exception{
        for(int i = 0; i <= 2 ; i++) {
            for(int j = 0 ; j < board[i].length ; j++) {
                if(board[i][j].equals(pos)) {
                    board[i][j] = player;
                }
            }
        }
        findWinner();
    }
    public static void main(String[] args) {
        do{
            System.out.print("Player 1 Name(X): ");
            X = kbd.nextLine().trim();
        }while(X.isBlank() || X.isEmpty());
            
        do{
            System.out.print("Player 2 Name(O): ");
            O = kbd.nextLine().trim();
        }while(O.isBlank() || O.isEmpty());

        playerMap.put("X",X);
        playerMap.put("O",O);

        do{
            try{    
                drawBoard();
                player = player.equalsIgnoreCase("X") ? "O":"X";
                System.out.print("Player "+playerMap.get(player)+" ["+player+"] It's your turn: ");
                String pos = kbd.nextLine();
                play(pos);
            }catch(Exception e){
                System.out.println("+-----------------------------------------+");
                System.out.printf("| %-38s |%n",e.getMessage());
                System.out.println("+-----------------------------------------+");
                kbd.nextLine();
            }
        }while(!gameOver);
        drawBoard();

        if(isTie())
            System.out.println("No Winner, Its Tie");
        else
            System.out.println("Congraturation player "+playerMap.get(player)+" You Won");
    }
}
