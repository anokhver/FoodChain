package cz.cvut.fel.omo.transactions;

public class TransactionReceiveResult
{
    private final Transaction transaction;
    private final TransactionState state;
    private TransactionReceiveResult(Transaction transaction, TransactionState state)
    {
        this.transaction = transaction;
        this.state = state;
    };

    public static TransactionReceiveResult createDeclinedTransaction()
    {
        return new TransactionReceiveResult(null, TransactionState.Declined);
    }

    public static TransactionReceiveResult createImpossibleTransactionResult()
    {
        return new TransactionReceiveResult(null, TransactionState.Impossible);
    }

    public static TransactionReceiveResult createAcceptedTransactionResult(Transaction transaction)
    {
        return new TransactionReceiveResult(transaction, TransactionState.Accepted);
    }

    public Transaction getTransaction()
    {
        return transaction;
    }

    public Boolean isDeclined()
    {
        return state.equals(TransactionState.Declined);
    }

    public Boolean сanBeFulfilled()
    {
        return state!=TransactionState.Impossible;
    }

    public Boolean isAccepted()
    {
        return state==TransactionState.Accepted;
    }
}
