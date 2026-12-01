package parcelplus.lab16.visitor;

public record InternationalShipment(String id, double weightKg, String country, double declaredValue) implements Shipment {

    @Override
    public void accept(ShipmentVisitor visitor) {
        visitor.visit(this);
    }
}
