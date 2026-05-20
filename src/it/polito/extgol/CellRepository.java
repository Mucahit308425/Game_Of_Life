package it.polito.extgol;

import java.util.Objects;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class CellRepository extends GenericExtGOLRepository<Cell, Long> {
    public CellRepository() {
        super(Cell.class);
    }

    public void load(Cell cell) {
        Objects.requireNonNull(cell, "Cell cannot be null");
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.merge(cell);
        tx.commit();
    }

}
