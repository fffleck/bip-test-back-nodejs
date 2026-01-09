package com.company.pix.repository;

import com.company.pix.domain.Pix;
import jakarta.persistence.*;

public class PixRepository {

    @PersistenceContext
    private EntityManager em;

    public Pix findByIdWithLock(Long id) {
        return em.find(Pix.class, id, LockModeType.PESSIMISTIC_WRITE);
    }

    public void save(Pix pix) {
        em.merge(pix);
    }
}
