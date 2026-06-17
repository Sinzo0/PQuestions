class ColdBox extends StorageUnit implements Refrigerated {
    double temperature;

    ColdBox(int id, double capacity, double temperature) {
        super(id, capacity);
        this.temperature = temperature;
    }

    @Override
    public void adjustTemp(double temperature) {
        this.temperature = temperature;
        System.out.println("Temperature adjusted to " + temperature + "°C");
    }

    @Override
    void displayInfo() {
        System.out.println("Storage Unit ID: " + id);
        System.out.println("Capacity: " + capacity + " units");
        System.out.println("Temperature: " + temperature + "°C");
    }
}