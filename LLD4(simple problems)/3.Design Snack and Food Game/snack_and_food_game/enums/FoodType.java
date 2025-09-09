package enums;

public enum FoodType {
    DIAMOND(25),
    GOLD(10),
    SILVER(5),
    BRONZE(1);

    private final int val;

    FoodType(int val) {
        this.val=val;
    }

    public int getValue() {
        return val;
    }
}
