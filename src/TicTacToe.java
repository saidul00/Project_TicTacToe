import Controller.GameController;
import Model.*;
import Service.winningStrategy.WinningStrategyName;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        GameController gameController = new GameController();
        int id = 1;
        List<Player> players = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to TicTacToe");

        System.out.println("Please Enter The Dimension of the Board");

        int dimension = sc.nextInt();
        System.out.println("Do you want Bot in the game ? Y or N ");
        String botAns = sc.next();
        if(botAns.equalsIgnoreCase("Y")){
            Player bot = new Bot(id++, BotDifficultyLevel.HARD);
            players.add(bot);
        }
        while(id < dimension){
            System.out.println("Please enter the player name");
            String playerName = sc.next();
            System.out.println("Please enter the player symbol");
            char symbol = sc.next().charAt(0);
            Player newPlayer = new Player(id++, playerName, symbol, PlayerType.HUMAN);
            players.add(newPlayer);
        }

        Collections.shuffle(players);

        Game game = gameController.createGame(dimension,players, WinningStrategyName.ORDERONEWINNINGSTRATEGY);
        int turnIndex = -1;
        while (game.getGameStatus().equals(GameStatus.IN_PROGRESS)){
            System.out.println("Current board state :");
            gameController.displayBoard(game);
            turnIndex++;
            turnIndex = turnIndex % players.size();
            Move movePlayed = gameController.executeMove(game, players.get(turnIndex));
            game.getMoves().add(movePlayed); //add moves
            game.getBoardsStates().add(new Board(game.getCurrentBoard())); //add board states
            Player winner = gameController.checkWinner(game, movePlayed);
            if(winner != null){
                game.setGameStatus(GameStatus.WINNER);
                System.out.println("WINNER IS : " + winner.getName());
                break;
            }
            if(game.getMoves().size() == game.getCurrentBoard().getDimension() * game.getCurrentBoard().getDimension()){
                game.setGameStatus(GameStatus.DRAW);
                System.out.println("GAME IS DRAW");
                break;
            }
            if(players.get(turnIndex).getPlayerType().equals(PlayerType.HUMAN)){
                System.out.println("Do you want to undo the last move ? Y or N ");
                String undoAns = sc.next();
                if(undoAns.equalsIgnoreCase("Y")){
                    gameController.undoMove(game, movePlayed);
                    turnIndex--;
                }
            }
        }
        System.out.println("Final Board Status");
        gameController.displayBoard(game);
        System.out.println("Do you want a replay ? Y or N ");
        String replayAns = sc.next();
        if(replayAns.equalsIgnoreCase("Y")){
            gameController.replayGame(game);
        }
    }
}
