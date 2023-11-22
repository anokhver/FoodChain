package cz.cvut.fel.omo.parties;

import cz.cvut.fel.omo.parties.interfaces.RequestSender;
import cz.cvut.fel.omo.transactions.Request;
import cz.cvut.fel.omo.transactions.Transaction;

public class BasicSender implements RequestSender {
    @Override
    public Transaction sendRequest(Request request)
    {
        Request newRequest = new Request(this, request.product(), request.quantity(),
                                            request.maxDuration(), request.currentDuration()+1,
                                            request.price());
        transaction = sendRequest(newRequest);
    }
}
