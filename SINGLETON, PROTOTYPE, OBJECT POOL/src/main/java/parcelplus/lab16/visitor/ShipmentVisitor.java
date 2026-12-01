package parcelplus.lab16.visitor;

public interface ShipmentVisitor {

    void visit(Letter letter);

    void visit(Parcel parcel);

    void visit(Freight freight);

    void visit(InternationalShipment shipment);
}
