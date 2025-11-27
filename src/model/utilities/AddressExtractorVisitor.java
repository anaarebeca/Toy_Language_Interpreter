package model.utilities;

import exceptions.VisitorException;
import model.values.IValueVisitor;
import model.values.IntValue;
import model.values.BoolValue;
import model.values.StringValue;
import model.values.RefValue;
import model.adt.MyIHeap;
import java.util.ArrayList;
import java.util.List;

public class AddressExtractorVisitor implements IValueVisitor<List<Integer>> {
    private final MyIHeap<Integer, model.values.IValue> heap;

    public AddressExtractorVisitor() {
        this.heap = null;  // For simple extraction (no heap following)
    }

    public AddressExtractorVisitor(MyIHeap<Integer, model.values.IValue> heap) {
        this.heap = heap;  // For recursive extraction with heap following
    }

    @Override
    public List<Integer> visit(IntValue value) throws VisitorException {
        return new ArrayList<>();
    }

    @Override
    public List<Integer> visit(BoolValue value) throws VisitorException {
        return new ArrayList<>();
    }

    @Override
    public List<Integer> visit(StringValue value) throws VisitorException {
        return new ArrayList<>();
    }

    @Override
    public List<Integer> visit(RefValue value) throws VisitorException {
        List<Integer> addresses = new ArrayList<>();
        int addr = value.getAddr();

        if (addr != 0) {
            addresses.add(addr);

            if (heap != null && heap.contains(addr)) {
                try {
                    model.values.IValue nestedValue = heap.get(addr);
                    addresses.addAll(nestedValue.accept(this));
                } catch (Exception e) {
                    //IM SKIPPING HERE
                }
            }
        }

        return addresses;
    }
}