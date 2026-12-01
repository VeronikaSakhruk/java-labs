package parcelplus.lab16.visitor;

public record Letter(String id, double weightKg) implements Shipment {

    @Override
    public void accept(ShipmentVisitor visitor) {
        visitor.visit(this);
    }
}
