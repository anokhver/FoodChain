package cz.cvut.fel.omo.transactions;

public class TransactionReceiveResult
{
    private final Transaction transaction;
    private final boolean isDeclined;
    private final Boolean canBeFulfilled;
    private TransactionReceiveResult(Transaction transaction, boolean isDeclined, Boolean canBeFulfilled)
    {
        this.transaction = transaction;
        this.isDeclined = isDeclined;
        this.canBeFulfilled = canBeFulfilled;
    };

    public static TransactionReceiveResult createDeclinedTransaction()
    {
        return new TransactionReceiveResult(null, true, null);
    }

    public static TransactionReceiveResult createImpossibleTransactionResult()
    {
        return new TransactionReceiveResult(null, false,false);
    }

    public static TransactionReceiveResult createAcceptedTransactionResult(Transaction transaction)
    {
        return new TransactionReceiveResult(transaction, false,true);
    }

    public Transaction getTransaction()
    {
        return transaction;
    }

    public Boolean isDeclined()
    {
        return isDeclined;
    }

    public Boolean сanBeFulfilled()
    {
        return canBeFulfilled;
    }

    public Boolean isAccepted()
    {
        return !isDeclined && canBeFulfilled;
    }
}
