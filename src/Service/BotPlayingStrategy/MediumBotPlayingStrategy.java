package Service.BotPlayingStrategy;

import Eceptions.GameOverException;
import Model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MediumBotPlayingStrategy implements BotPlayingStrategy {
    private final Random random = new Random();

    @Override
    public Move makeMove(Board board, Player bot) {
        List<Cell> emptyCells = new ArrayList<>();
        List<List<Cell>> matrix = board.getMatrix();

        for (List<Cell> row : matrix) {
            for (Cell cell : row) {
                if (cell.getCellState().equals(CellState.EMPTY)) {
                    emptyCells.add(cell);
                }
            }
        }

        if (emptyCells.isEmpty()) {
            throw new GameOverException("There are no empty cells in the board");
        }

        Cell chosen = emptyCells.get(random.nextInt(emptyCells.size()));
        chosen.setPlayer(bot);
        chosen.setCellState(CellState.FILLED);
        return new Move(chosen, bot);
    }
}
