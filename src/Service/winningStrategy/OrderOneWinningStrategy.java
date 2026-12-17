package Service.winningStrategy;

import Model.Board;
import Model.Move;
import Model.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OrderOneWinningStrategy implements WinningStrategy {
    private int dimension;
    private List<HashMap<Character, Integer>> rowHashMaps;
    private List<HashMap<Character, Integer>> colHashMaps;
    private HashMap<Character, Integer> leftDiagnalHashMap;
    private HashMap<Character, Integer> rightDiagnalHashMap;
    private HashMap<Character, Integer> cornersHashMap;

    public OrderOneWinningStrategy(int dimension) {
        this.dimension = dimension;
        rowHashMaps = new ArrayList<>();
        colHashMaps = new ArrayList<>();
        for(int i=0;i<dimension;i++){
            rowHashMaps.add(new HashMap<>());
            colHashMaps.add(new HashMap<>());
        }
        leftDiagnalHashMap = new HashMap<>();
        rightDiagnalHashMap = new HashMap<>();
        cornersHashMap = new HashMap<>();
    }

    @Override
    public Player checkWinner(Board board, Move lastMove) {
        Player player = lastMove.getPlayer();
        char symbol = player.getSymbol();
        int row = lastMove.getCell().getRow();
        int col = lastMove.getCell().getCol();

        if(rowWinnerChecker(row, symbol)){
            return player;
        } else if (colWinnerChecker(col, symbol)) {
            return player;
        } else if (leftDiagnalChecker(row, col) && leftDiagonalWinnerChecker(symbol)) {
            return player;
        } else if (rightDiagnalChecker(row, col) && rightDiagonalWinnerChecker(symbol)) {
            return player;
        } else if (cornerChecker(row, col) && cornersWinnerChecker(symbol)) {
            return player;
        }
        return null;
    }

    @Override
    public void handleUndo(Board board, Move lastMove) {
        Player player = lastMove.getPlayer();
        char symbol = player.getSymbol();
        int row = lastMove.getCell().getRow();
        int col = lastMove.getCell().getCol();

        decrementCount(rowHashMaps.get(row), symbol);
        decrementCount(colHashMaps.get(col), symbol);
        if (leftDiagnalChecker(row, col)) {
            decrementCount(leftDiagnalHashMap, symbol);
        }
        if (rightDiagnalChecker(row, col)) {
            decrementCount(rightDiagnalHashMap, symbol);
        }
        if (cornerChecker(row, col)) {
            decrementCount(cornersHashMap, symbol);
        }
    }

    private void decrementCount(HashMap<Character, Integer> map, char symbol) {
        if (map.containsKey(symbol)) {
            int count = map.get(symbol);
            if (count <= 1) {
                map.remove(symbol);
            } else {
                map.put(symbol, count - 1);
            }
        }
    }

    private boolean leftDiagnalChecker(int row, int col){
        return row == col;
    }
    private boolean rightDiagnalChecker(int row, int col){
        return row + col == dimension - 1;
    }
    private boolean cornerChecker(int row, int col){
        return (row == 0 || row == dimension - 1) && (col == 0 || col == dimension - 1);
    }

    private boolean rowWinnerChecker(int row, char symbol){
        HashMap<Character, Integer> rowHashMap = rowHashMaps.get(row);
        if(rowHashMap.containsKey(symbol)){
            rowHashMap.put(symbol, rowHashMap.get(symbol)+1);
            return rowHashMap.get(symbol) == dimension;
        }else {
            rowHashMap.put(symbol,1);
        }
        return false;
    }
    private boolean colWinnerChecker(int col, char symbol){
        HashMap<Character, Integer> colHashMap = colHashMaps.get(col);
        if(colHashMap.containsKey(symbol)){
            colHashMap.put(symbol, colHashMap.get(symbol)+1);
            return colHashMap.get(symbol) == dimension;
        }else {
            colHashMap.put(symbol,1);
        }
        return false;
    }
    private boolean leftDiagonalWinnerChecker(char symbol){
        if(leftDiagnalHashMap.containsKey(symbol)){
            leftDiagnalHashMap.put(symbol, leftDiagnalHashMap.get(symbol)+1);
            return leftDiagnalHashMap.get(symbol) == dimension;
        }else {
            leftDiagnalHashMap.put(symbol,1);
        }
        return false;
    }
    private boolean rightDiagonalWinnerChecker(char symbol){
        if(rightDiagnalHashMap.containsKey(symbol)){
            rightDiagnalHashMap.put(symbol, rightDiagnalHashMap.get(symbol)+1);
            return rightDiagnalHashMap.get(symbol) == dimension;
        }else {
            rightDiagnalHashMap.put(symbol,1);
        }
        return false;
    }
    private boolean cornersWinnerChecker(char symbol){
        if(cornersHashMap.containsKey(symbol)){
            cornersHashMap.put(symbol, cornersHashMap.get(symbol)+1);
            return cornersHashMap.get(symbol) == 4;
        }else{
            cornersHashMap.put(symbol,1);
        }
        return false;
    }
}
