package com.example.test;

import org.hibernate.Session;

import com.example.util.HibernateUtil;

public class HibernateTest {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            System.out.println("Hibernate SessionFactory is working!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
