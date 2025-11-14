package com.example.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.model.Agent;
import com.example.util.HibernateUtil;

public class AgentDAO {

    public void save(Agent agent) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(agent); // Hibernate 6
            tx.commit();
        }
    }

    public List<Agent> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Agent", Agent.class).list();
        }
    }
}
