package my.work.demo.enumm;

public enum Material {
    WOOD(30), STONE(10), METAL(10);

    private final int price;

    Material(int price) {
        this.price = price;
    }

    public int getPrice() {
        return this.price;
    }
}

class Test {
    static void main() {
        for (var material : Material.values()) {
            System.out.printf("%d : %s - %d \n", material.ordinal(), material.name(), material.getPrice());
        }
    }
}




