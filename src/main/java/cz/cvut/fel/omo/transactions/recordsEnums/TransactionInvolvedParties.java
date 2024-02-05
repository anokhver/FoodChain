package cz.cvut.fel.omo.transactions.recordsEnums;

import cz.cvut.fel.omo.parties.interfaces.Party;

public record TransactionInvolvedParties(Party sender, Party receiver)
{
}
