package parcelplus.lab16.visitor;

public record Parcel(String id, double weightKg, double declaredValue) implements Shipment {

    @Override
    public void accept(ShipmentVisitor visitor) {
        visitor.visit(this);
    }
}
