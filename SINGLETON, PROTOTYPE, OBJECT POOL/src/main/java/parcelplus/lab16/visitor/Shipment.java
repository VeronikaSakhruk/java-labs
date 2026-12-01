package parcelplus.lab16.visitor;

public interface Shipment {

    String id();

    void accept(ShipmentVisitor visitor);
}
