package com.klef.fsad.exam;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class TicketService {
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void insertTicket(Ticket t) {
        em.persist(t);
    }

    @Transactional
    public void updateTicket(String name, String status, int id) {
        String hql = "update Ticket set name=?1, status=?2 where id=?3";
        em.createQuery(hql)
          .setParameter(1, name)
          .setParameter(2, status)
          .setParameter(3, id)
          .executeUpdate();
    }
}