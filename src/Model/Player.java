package Model;

import java.util.Scanner;

public class Player {
    private int id;
    private String name;
    private char symbol;
    private PlayerType playerType;

    public Player() {
    }

    public Player(int id, String name, char symbol, PlayerType playerType) {
        this.id = id;
        this.name = name;
        this.symbol = symbol;
        this.playerType = playerType;
    }

    public Move makeMove(Board board) {
        Scanner sc = new Scanner(System.in);
        int dimension = board.getDimension();
        while (true) {
            System.out.println("enter the row for target cell :");
            int row = sc.nextInt();
            System.out.println("enter the column for target cell :");
            int col = sc.nextInt();

            if (row < 0 || row >= dimension || col < 0 || col >= dimension) {
                System.out.println("Invalid coordinates! Please enter row and column between 0 and " + (dimension - 1) + ".");
                continue;
            }

            Cell cellPlayedOn = board.getMatrix().get(row).get(col);
            if (!cellPlayedOn.getCellState().equals(CellState.EMPTY)) {
                System.out.println("Cell is already occupied! Please choose another cell.");
                continue;
            }

            cellPlayedOn.setCellState(CellState.FILLED);
            cellPlayedOn.setPlayer(this);
            return new Move(cellPlayedOn, this);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    public void setPlayerType(PlayerType playerType) {
        this.playerType = playerType;
    }
}
