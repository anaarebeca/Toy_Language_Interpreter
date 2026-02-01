package model.adt;

import exceptions.MyException;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class MySemaphoreTable implements MyISemaphoreTable {
    private final HashMap<Integer, Pair<Integer, List<Integer>>> table;
    private int freeAddress;
    private final Lock lock;

    public MySemaphoreTable() {
        this.table = new HashMap<>();
        this.freeAddress = 1;
        this.lock = new ReentrantLock();
    }

    @Override
    public int allocate(int value, List<Integer> list) {
        lock.lock();
        try {
            int address = freeAddress;
            table.put(address, new Pair<>(value, new ArrayList<>(list)));
            freeAddress++;
            return address;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void update(int address, int value, List<Integer> list) throws MyException {
        lock.lock();
        try {
            if (!table.containsKey(address)) {
                throw new MyException("SemaphoreTable: Address " + address + " not found");
            }
            table.put(address, new Pair<>(value, new ArrayList<>(list)));
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int getValue(int address) throws MyException {
        lock.lock();
        try {
            if (!table.containsKey(address)) {
                throw new MyException("SemaphoreTable: Address " + address + " not found");
            }
            return table.get(address).getFirst();
        } finally {
            lock.unlock();
        }
    }

    @Override
    public List<Integer> getList(int address) throws MyException {
        lock.lock();
        try {
            if (!table.containsKey(address)) {
                throw new MyException("SemaphoreTable: Address " + address + " not found");
            }
            return new ArrayList<>(table.get(address).getSecond());
        } finally {
            lock.unlock();
        }
    }

    @Override
    public boolean contains(int address) {
        lock.lock();
        try {
            return table.containsKey(address);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void deallocate(int address) throws MyException {
        lock.lock();
        try {
            if (!table.containsKey(address)) {
                throw new MyException("SemaphoreTable: Address " + address + " not found");
            }
            table.remove(address);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public HashMap<Integer, Pair<Integer, List<Integer>>> getContent() {
        lock.lock();
        try {
            HashMap<Integer, Pair<Integer, List<Integer>>> copy = new HashMap<>();
            for (Map.Entry<Integer, Pair<Integer, List<Integer>>> entry : table.entrySet()) {
                copy.put(entry.getKey(),
                        new Pair<>(entry.getValue().getFirst(),
                                new ArrayList<>(entry.getValue().getSecond())));
            }
            return copy;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void setContent(HashMap<Integer, Pair<Integer, List<Integer>>> newContent) {
        lock.lock();
        try {
            this.table.clear();
            for (Map.Entry<Integer, Pair<Integer, List<Integer>>> entry : newContent.entrySet()) {
                this.table.put(entry.getKey(),
                        new Pair<>(entry.getValue().getFirst(),
                                new ArrayList<>(entry.getValue().getSecond())));
            }
            // Update free address
            this.freeAddress = newContent.keySet().stream()
                    .mapToInt(Integer::intValue)
                    .max()
                    .orElse(0) + 1;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int getFreeAddress() {
        lock.lock();
        try {
            return freeAddress;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        lock.lock();
        try {
            if (table.isEmpty()) {
                return "SemaphoreTable: {}";
            }

            StringBuilder sb = new StringBuilder();
            sb.append("SemaphoreTable: {\n");
            for (Map.Entry<Integer, Pair<Integer, List<Integer>>> entry : table.entrySet()) {
                sb.append("  ").append(entry.getKey())
                        .append(" -> ")
                        .append(entry.getValue().toString())
                        .append("\n");
            }
            sb.append("}");
            return sb.toString();
        } finally {
            lock.unlock();
        }
    }
}