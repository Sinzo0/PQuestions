class WarehouseSystem {
    public static void main(String[] args) {
        ColdBox box = new ColdBox(101, 500, 4);

        box.displayInfo();
        box.adjustTemp(2);
    }
}