package com.airtribe.meditrack.util;

import java.util.*;

public class DataStore<T> {
    private final Map<String, T> storage = new HashMap<>();

    public void add(String id, T item) {
        storage.put(id, item);
    }

    public T getById(String id) {
        return storage.get(id);
    }

    public List<T> getAll() {
        return new ArrayList<>(storage.values());
    }

    public boolean remove(String id) {
        return storage.remove(id) != null;
    }

    public int count() {
        return storage.size();
    }
}

