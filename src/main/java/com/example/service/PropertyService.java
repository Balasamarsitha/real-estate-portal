package com.example.service;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.example.model.Property;
import com.example.util.HibernateUtil;

public class PropertyService {

    // Add or persist a property
    public void add(Property property) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(property); // Hibernate 6: use persist instead of save
            tx.commit();
        }
    }

    // Get all properties
    public List<Property> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Property> query = session.createQuery("FROM Property", Property.class);
            return query.list();
        }
    }

    // Delete property by ID (int or long)
    public void delete(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Property property = session.find(Property.class, id);
            if (property != null) {
                session.remove(property);
            }
            tx.commit();
        }
    }

    // Find property by ID
    public Property findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Property.class, id);
        }
    }
}
