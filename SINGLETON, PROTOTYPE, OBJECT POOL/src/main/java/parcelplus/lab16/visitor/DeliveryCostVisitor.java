package parcelplus.lab16.visitor;

import parcelplus.Log;

public class DeliveryCostVisitor implements ShipmentVisitor {

    private double total;

    public double total() {
        return total;
    }

    @Override
    public void visit(Letter letter) {
        add("Letter " + letter.id(), 15);
    }

    @Override
    public void visit(Parcel parcel) {
        add("Parcel " + parcel.id(), 50 + 12 * parcel.weightKg());
    }

    @Override
    public void visit(Freight freight) {
        add("Freight " + freight.id(), 200 + 3 * freight.weightKg() + 40 * freight.volumeM3());
    }

    @Override
    public void visit(InternationalShipment shipment) {
        add("International " + shipment.id(), 300 + 25 * shipment.weightKg() + 0.02 * shipment.declaredValue());
    }

    private void add(String name, double cost) {
        total += cost;
        Log.log("DeliveryCostVisitor", name + ": " + Log.fmt(cost) + " UAH, running total " + Log.fmt(total) + " UAH");
    }
}
