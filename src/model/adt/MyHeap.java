package model.adt;

import exceptions.HeapException;
import model.values.IValue;
import java.util.HashMap;
import java.util.Map;

public class MyHeap implements MyIHeap<Integer, IValue> {
    private final HashMap<Integer, IValue> heap;
    private int freeAddress;

    public MyHeap() {
        this.heap = new HashMap<>();
        this.freeAddress = 1;
    }

    @Override
    public Integer allocate(IValue value) {
//        int address = freeAddress;
        heap.put(freeAddress, value);
  //      freeAddress++;
        return freeAddress++;
    }

    @Override
    public IValue get(Integer address) throws HeapException {
        if (!heap.containsKey(address)) {
            throw new HeapException("Heap: Address " + address + " not allocated");
        }
        return heap.get(address);
    }

    @Override
    public void put(Integer address, IValue value) throws HeapException {
        if (address == 0) {
            throw new HeapException("Heap: Cannot write to null address");
        }
        heap.put(address, value);
    }

    @Override
    public void update(Integer address, IValue value) throws HeapException {
        if (!heap.containsKey(address)) {
            throw new HeapException("Heap: Address " + address + " not found for update");
        }
        heap.put(address, value);
    }

    @Override
    public void deallocate(Integer address) throws HeapException {
        if (!heap.containsKey(address)) {
            throw new HeapException("Heap: Address " + address + " not found for deallocation");
        }
        heap.remove(address);
    }

    @Override
    public boolean contains(Integer address) {
        return heap.containsKey(address);
    }

    @Override
    public HashMap<Integer, IValue> getContent() {
        return new HashMap<>(heap);
    }

    @Override
    public void setContent(HashMap<Integer, IValue> newContent) {
        this.heap.clear();
        this.heap.putAll(newContent);
        this.freeAddress = newContent.keySet().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0) + 1;
    }

    @Override
    public Integer getFreeAddress() {
        return freeAddress;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Heap: {");
        for (Map.Entry<Integer, IValue> entry : heap.entrySet()) {
            sb.append(entry.getKey()).append("->").append(entry.getValue().toString());
            sb.append(", ");
        }
        if (!heap.isEmpty()) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("}");
        return sb.toString();
    }
}