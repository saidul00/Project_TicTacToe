package Controller;

import Model.Board;
import Model.Cell;
import Model.CellState;
import Model.Game;
import Model.GameStatus;
import Model.Move;
import Model.Player;
import Service.winningStrategy.WinningStrategy;
import Service.winningStrategy.WinningStrategyFactory;
import Service.winningStrategy.WinningStrategyName;

import java.util.List;
import java.util.Map;

public class GameController {
    public Game createGame(int dimension, List<Player> players, WinningStrategyName strategyName){
        return Game.builder()
                .setDimension(dimension)
                .setPlayers(players)
                .setWinningStrategy(WinningStrategyFactory.getWinningStrategy(strategyName, dimension))
                .build();
    }
    public void displayBoard(Game game){
        game.getCurrentBoard().displayBoard();
    }
    public GameStatus getGameStatus(Game game){
        return game.getGameStatus();
    }
    public Move executeMove(Game game, Player player){
        return player.makeMove(game.getCurrentBoard());
    }
    public Player checkWinner(Game game, Move lastMovePlayed){
        return game.getWinningStrategy().checkWinner(game.getCurrentBoard(),lastMovePlayed);
    }
    public Game undoMove(Game game, Move lastMovePlayed){
        if (lastMovePlayed == null) {
            return game;
        }
        game.getWinningStrategy().handleUndo(game.getCurrentBoard(), lastMovePlayed);
        Cell cell = lastMovePlayed.getCell();
        cell.setCellState(CellState.EMPTY);
        cell.setPlayer(null);

        List<Move> moves = game.getMoves();
        if (!moves.isEmpty()) {
            moves.remove(moves.size() - 1);
        }

        List<Board> boardStates = game.getBoardsStates();
        if (!boardStates.isEmpty()) {
            boardStates.remove(boardStates.size() - 1);
        }
        return game;
    }
    public Game replayGame(Game game){
        List<Board> boardStates = game.getBoardsStates();
        if (boardStates.isEmpty()) {
            System.out.println("No moves to replay.");
            return game;
        }
        System.out.println("--- Game Replay ---");
        for (int i = 0; i < boardStates.size(); i++) {
            System.out.println("Move " + (i + 1) + ":");
            boardStates.get(i).displayBoard();
            System.out.println();
        }
        return game;
    }
}
