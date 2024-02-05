package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.transactions.recordsEnums.TransactionStatus;

public class TransactionReceiveResult
{
    private final Transaction transaction;
    private final TransactionStatus state;
    private TransactionReceiveResult(Transaction transaction, TransactionStatus state)
    {
        this.transaction = transaction;
        this.state = state;
    }

    public static TransactionReceiveResult createDeclinedTransaction()
    {
        return new TransactionReceiveResult(null, TransactionStatus.Declined);
    }

    public static TransactionReceiveResult createImpossibleTransactionResult()
    {
        return new TransactionReceiveResult(null, TransactionStatus.Impossible);
    }

    public static TransactionReceiveResult createAcceptedTransactionResult(Transaction transaction)
    {
        return new TransactionReceiveResult(transaction, TransactionStatus.Accepted);
    }

    public Transaction getTransaction()
    {
        return transaction;
    }

    public Boolean isDeclined()
    {
        return state.equals(TransactionStatus.Declined);
    }

    public Boolean canBeFulfilled()
    {
        return state!= TransactionStatus.Impossible;
    }

    public Boolean isAccepted()
    {
        return state== TransactionStatus.Accepted;
    }
}
