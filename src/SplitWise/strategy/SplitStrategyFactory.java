package SplitWise.strategy;

import SplitWise.enu.SplitStrategyType;

public class SplitStrategyFactory {

    public static SplitStrategy getSplitStrategy(SplitStrategyType splitStrategyType) {
        switch (splitStrategyType) {
            case EQUAL:
                return new EqualSplitStrategy();
            case EXACT:
                return new ExactSplitStrategy();
            case PERCENTAGE:
                return new PercentageSplitStrategy();
            default:
                throw new IllegalArgumentException("Invalid split strategy type: " + splitStrategyType);
        }
    }
}
