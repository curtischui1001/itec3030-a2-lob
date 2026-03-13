package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.GoodNews;
import ca.yorku.cmg.lob.stockexchange.events.BadNews;

public class ConservativeStrategy implements ITradingStrategy {

    @Override
    public void actOnEvent(Event e, int pos, int price) {

        if (e instanceof GoodNews) {
            System.out.println("Conservative: Buy small quantity");
        }
        else if (e instanceof BadNews) {
            System.out.println("Conservative: Sell small quantity");
        }

    }
}