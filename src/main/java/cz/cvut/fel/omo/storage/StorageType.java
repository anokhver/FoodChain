package cz.cvut.fel.omo.storage;

public enum StorageType {
    LongTermStorage,
    ShortTermStorage;

    @Override
    public String toString() {
        return switch (this) {
            case LongTermStorage -> "Long Term Storage";
            case ShortTermStorage -> "Short Term Storage";
            default -> throw new IllegalArgumentException();
        };
    }
}
