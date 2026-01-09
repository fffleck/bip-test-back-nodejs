
package com.company.pix.support;

import com.company.pix.domain.Pix;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPixRepository {

    private final Map<Long, Pix> store = new ConcurrentHashMap<>();

    public Pix findById(Long id) {
        return store.get(id);
    }

    public synchronized Pix findByIdWithLock(Long id) {
        return store.get(id);
    }

    public void save(Pix pix) {
        store.put(pix.getId(), pix);
    }
}
