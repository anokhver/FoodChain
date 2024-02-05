package cz.cvut.fel.omo.parties.producing;

public enum ProducerType
{
    Milk,
    Tomato,
    Wheat,
    Pork;

    @Override
    public String toString() {
    return switch (this) {
        case Milk -> "Milk Producer";
        case Tomato -> "Tomato Producer";
        case Wheat -> "Wheat Producer";
        case Pork -> "Pork Producer";
        default -> throw new IllegalArgumentException();
    };
    }

}
