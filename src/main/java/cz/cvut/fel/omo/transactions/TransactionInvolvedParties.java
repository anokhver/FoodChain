package cz.cvut.fel.omo.transactions;

import cz.cvut.fel.omo.parties.Party;

public record TransactionInvolvedParties(Party sender, Party receiver)
{
}
