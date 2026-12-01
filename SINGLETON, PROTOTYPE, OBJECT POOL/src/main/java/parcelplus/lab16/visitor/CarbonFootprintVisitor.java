package parcelplus.lab16.visitor;

import parcelplus.Log;

public class CarbonFootprintVisitor implements ShipmentVisitor {

    private double total;

    public double total() {
        return total;
    }

    @Override
    public void visit(Letter letter) {
        add("Letter " + letter.id(), 0.02);
    }

    @Override
    public void visit(Parcel parcel) {
        add("Parcel " + parcel.id(), 0.4 * parcel.weightKg());
    }

    @Override
    public void visit(Freight freight) {
        add("Freight " + freight.id(), 1.5 * freight.weightKg() + 10 * freight.volumeM3());
    }

    @Override
    public void visit(InternationalShipment shipment) {
        add("International " + shipment.id(), 2.5 * shipment.weightKg());
    }

    private void add(String name, double kgCo2) {
        total += kgCo2;
        Log.log("CarbonFootprintVisitor", name + ": " + Log.fmt(kgCo2) + " kg CO2, running total "
                + Log.fmt(total) + " kg CO2");
    }
}
