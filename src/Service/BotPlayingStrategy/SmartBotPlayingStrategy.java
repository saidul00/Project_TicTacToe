package Service.BotPlayingStrategy;

import Eceptions.GameOverException;
import Model.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SmartBotPlayingStrategy implements BotPlayingStrategy {

    @Override
    public Move makeMove(Board board, Player bot) {
        List<List<Cell>> matrix = board.getMatrix();
        int dim = board.getDimension();
        char botSymbol = bot.getSymbol();

        List<Cell> emptyCells = new ArrayList<>();
        Set<Character> opponentSymbols = new HashSet<>();

        for (List<Cell> row : matrix) {
            for (Cell cell : row) {
                if (cell.getCellState().equals(CellState.EMPTY)) {
                    emptyCells.add(cell);
                } else if (cell.getPlayer() != null && cell.getPlayer().getSymbol() != botSymbol) {
                    opponentSymbols.add(cell.getPlayer().getSymbol());
                }
            }
        }

        if (emptyCells.isEmpty()) {
            throw new GameOverException("There are no empty cells in the board");
        }

        // 1. Take an immediate winning move if available
        for (Cell cell : emptyCells) {
            if (isWinningMove(matrix, dim, cell.getRow(), cell.getCol(), botSymbol)) {
                return playMove(cell, bot);
            }
        }

        // 2. Block any opponent's immediate winning move
        for (char oppSymbol : opponentSymbols) {
            for (Cell cell : emptyCells) {
                if (isWinningMove(matrix, dim, cell.getRow(), cell.getCol(), oppSymbol)) {
                    return playMove(cell, bot);
                }
            }
        }

        // 3. Prefer the center cell if empty
        int center = dim / 2;
        Cell centerCell = matrix.get(center).get(center);
        if (centerCell.getCellState().equals(CellState.EMPTY)) {
            return playMove(centerCell, bot);
        }

        // 4. Prefer an empty corner
        int[][] corners = {{0, 0}, {0, dim - 1}, {dim - 1, 0}, {dim - 1, dim - 1}};
        for (int[] c : corners) {
            Cell corner = matrix.get(c[0]).get(c[1]);
            if (corner.getCellState().equals(CellState.EMPTY)) {
                return playMove(corner, bot);
            }
        }

        // 5. Fallback: pick the first available empty cell
        return playMove(emptyCells.get(0), bot);
    }

    private Move playMove(Cell cell, Player bot) {
        cell.setPlayer(bot);
        cell.setCellState(CellState.FILLED);
        return new Move(cell, bot);
    }

    private boolean isWinningMove(List<List<Cell>> matrix, int dim, int row, int col, char symbol) {
        // Check row
        boolean win = true;
        for (int j = 0; j < dim; j++) {
            if (j != col && !hasSymbol(matrix.get(row).get(j), symbol)) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Check column
        win = true;
        for (int i = 0; i < dim; i++) {
            if (i != row && !hasSymbol(matrix.get(i).get(col), symbol)) {
                win = false;
                break;
            }
        }
        if (win) return true;

        // Check left diagonal
        if (row == col) {
            win = true;
            for (int i = 0; i < dim; i++) {
                if (i != row && !hasSymbol(matrix.get(i).get(i), symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Check right diagonal
        if (row + col == dim - 1) {
            win = true;
            for (int i = 0; i < dim; i++) {
                if (i != row && !hasSymbol(matrix.get(i).get(dim - 1 - i), symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // Check 4 corners (matches OrderOneWinningStrategy)
        if ((row == 0 || row == dim - 1) && (col == 0 || col == dim - 1)) {
            int[][] corners = {{0, 0}, {0, dim - 1}, {dim - 1, 0}, {dim - 1, dim - 1}};
            win = true;
            for (int[] c : corners) {
                if ((c[0] != row || c[1] != col) && !hasSymbol(matrix.get(c[0]).get(c[1]), symbol)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        return false;
    }

    private boolean hasSymbol(Cell cell, char symbol) {
        return cell.getCellState().equals(CellState.FILLED)
                && cell.getPlayer() != null
                && cell.getPlayer().getSymbol() == symbol;
    }
}
