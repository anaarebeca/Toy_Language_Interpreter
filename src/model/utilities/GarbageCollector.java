package model.utilities;

import model.values.IValue;
import model.values.RefValue;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class GarbageCollector {

    public static HashMap<Integer, IValue> unsafeGarbageCollector(List<Integer> symTableAddr, HashMap<Integer, IValue> heap) {
        return heap.entrySet().stream()
                .filter(e -> symTableAddr.contains(e.getKey()))
                .collect(Collectors.toMap(
                        HashMap.Entry::getKey,
                        HashMap.Entry::getValue,
                        (a, b) -> b,
                        HashMap::new
                ));
    }

    public static HashMap<Integer, IValue> safeGarbageCollector(List<Integer> symTableAddr, HashMap<Integer, IValue> heap) {
        Set<Integer> reachable = new HashSet<>();

        reachable.addAll(symTableAddr);

        boolean changed;
        do {
            changed = false;
            for (Integer addr : new HashSet<>(reachable)) {
                IValue value = heap.get(addr);
                if (value instanceof RefValue) {
                    int refAddr = ((RefValue) value).getAddr();
                    if (refAddr != 0 && !reachable.contains(refAddr) && heap.containsKey(refAddr)) {
                        reachable.add(refAddr);
                        changed = true;
                    }
                }
            }
        } while (changed);

        return heap.entrySet().stream()
                .filter(e -> reachable.contains(e.getKey()))
                .collect(Collectors.toMap(
                        HashMap.Entry::getKey,
                        HashMap.Entry::getValue,
                        (a, b) -> b,
                        HashMap::new
                ));
    }

    public static List<Integer> getAddrFromSymTable(java.util.Collection<IValue> symTableValues) {
        return symTableValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> ((RefValue) v).getAddr())
                .collect(Collectors.toList());
    }
}