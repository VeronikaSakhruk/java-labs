package parcelplus.lab16.visitor;

import parcelplus.Log;

public class CustomsInfoVisitor implements ShipmentVisitor {

    private int declarations;

    public int declarations() {
        return declarations;
    }

    @Override
    public void visit(Letter letter) {
        skip("Letter " + letter.id());
    }

    @Override
    public void visit(Parcel parcel) {
        skip("Parcel " + parcel.id());
    }

    @Override
    public void visit(Freight freight) {
        skip("Freight " + freight.id());
    }

    @Override
    public void visit(InternationalShipment shipment) {
        declarations++;
        Log.log("CustomsInfoVisitor", "Customs declaration for " + shipment.id() + ": destination "
                + shipment.country() + ", declared value " + Log.fmt(shipment.declaredValue())
                + " UAH, weight " + Log.fmt(shipment.weightKg()) + " kg");
    }

    private void skip(String name) {
        Log.log("CustomsInfoVisitor", name + ": skipped (domestic)");
    }
}
