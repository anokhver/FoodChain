package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.SingletonLogger;
import cz.cvut.fel.omo.comunication.MessageType;
import cz.cvut.fel.omo.sendable.Product;
import cz.cvut.fel.omo.sendable.ProductType;
import cz.cvut.fel.omo.transactions.recordsEnums.ChannelType;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionData;
import cz.cvut.fel.omo.transactions.recordsEnums.TransactionInvolvedParties;

import java.util.logging.Level;
import java.util.logging.Logger;

public class MoneyChannel extends Channel
{
    MoneyChannel()
    {
        super(ChannelType.Money);
    }

    private static final Logger logger = SingletonLogger.getInstance();
    @Override
    public Transaction createTransaction(TransactionInvolvedParties parties, TransactionData data, boolean executeImmediately)
    {
        logger.log(Level.INFO, "Created money transaction");
        Product money = new Product(ProductType.Money, data.price());
        TransactionData moneyTransferData = new TransactionData(money, null);
        //Money transfer is done in opposite direction compared to transfer of product
        TransactionInvolvedParties inversedParties = new TransactionInvolvedParties(parties.receiver(), parties.sender());
        Transaction transaction = new Transaction(inversedParties, moneyTransferData, executeImmediately, null);
        transaction.setPreviousTransaction(lastTransaction);
        lastTransaction=transaction;

        return transaction;
    }
    @Override
    public void OnNotified(Object sender, MessageType type, Object data)
    {
        if (type==MessageType.TransactionEnded && sender instanceof Transaction endedTransaction)
        {
            createTransaction(endedTransaction.getInvolvedParties(), endedTransaction.getData(), true);
        }

    }
}
