package com.example.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.model.Property;
import com.example.util.HibernateUtil;

public class PropertyDAO {

    public void save(Property property) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(property); // use persist instead of save
            tx.commit();
        }
    }
}
