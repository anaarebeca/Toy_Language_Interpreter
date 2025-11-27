package model.utilities;

import model.values.IValue;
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
        AddressExtractorVisitor extractor = new AddressExtractorVisitor();

        reachable.addAll(symTableAddr);

        boolean changed;
        do {
            changed = false;
            for (Integer addr : new HashSet<>(reachable)) {
                if (heap.containsKey(addr)) {
                    IValue value = heap.get(addr);
                    try {
                        List<Integer> nestedAddresses = value.accept(extractor);
                        for (Integer nestedAddr : nestedAddresses) {
                            if (nestedAddr != 0 && !reachable.contains(nestedAddr) && heap.containsKey(nestedAddr)) {
                                reachable.add(nestedAddr);
                                changed = true;
                            }
                        }
                    } catch (Exception e) {
                        //SKIPPING HERE AGAIN
                    }
                }
            }
        } while (changed);

        final Set<Integer> finalReachable = reachable;
        return heap.entrySet().stream()
                .filter(e -> finalReachable.contains(e.getKey()))
                .collect(Collectors.toMap(
                        HashMap.Entry::getKey,
                        HashMap.Entry::getValue,
                        (a, b) -> b,
                        HashMap::new
                ));
    }

    public static List<Integer> getAddrFromSymTable(java.util.Collection<IValue> symTableValues) {
        AddressExtractorVisitor extractor = new AddressExtractorVisitor();
        return symTableValues.stream()
                .flatMap(v -> {
                    try {
                        return v.accept(extractor).stream();
                    } catch (Exception e) {
                        return java.util.stream.Stream.empty();
                    }
                })
                .collect(Collectors.toList());
    }
}