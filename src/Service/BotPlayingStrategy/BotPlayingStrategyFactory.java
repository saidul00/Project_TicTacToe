package Service.BotPlayingStrategy;

import Model.BotDifficultyLevel;

public class BotPlayingStrategyFactory {
    public static BotPlayingStrategy getBotPlayingStrategy(BotDifficultyLevel difficultyLevel) {
        if (difficultyLevel == null) {
            return new RandomBotPlayingStrategy();
        }
        return switch (difficultyLevel) {
            case EASY -> new RandomBotPlayingStrategy();
            case MEDIUM -> new MediumBotPlayingStrategy();
            case HARD -> new SmartBotPlayingStrategy();
        };
    }
}
