package cz.cvut.fel.omo.parties.interfaces;


/**
 * Enum representing the type of the party
 */
public enum PartyType
{
    enCONSUMER,
    enSELLER,
    enPROCESSOR,
    enPRODUCER;
    @Override
    public String toString() {
        return switch (this) {
            case enCONSUMER -> "Consumer";
            case enSELLER -> "Seller";
            case enPROCESSOR -> "Processor";
            case enPRODUCER -> "Producer";
            default -> throw new IllegalArgumentException();
        };
    }
}
