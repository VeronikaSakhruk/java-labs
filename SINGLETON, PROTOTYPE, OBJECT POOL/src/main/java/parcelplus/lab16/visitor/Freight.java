package parcelplus.lab16.visitor;

public record Freight(String id, double weightKg, double volumeM3) implements Shipment {

    @Override
    public void accept(ShipmentVisitor visitor) {
        visitor.visit(this);
    }
}
