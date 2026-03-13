package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.GoodNews;
import ca.yorku.cmg.lob.stockexchange.events.BadNews;

public class AggressiveStrategy implements ITradingStrategy {

    @Override
    public void actOnEvent(Event e, int pos, int price) {

        if (e instanceof GoodNews) {
            System.out.println("Aggressive: Buy large quantity");
        }
        else if (e instanceof BadNews) {
            System.out.println("Aggressive: Sell large quantity");
        }

    }
}