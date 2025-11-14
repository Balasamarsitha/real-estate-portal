package com.example.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@Named("realEstateBean")
@ApplicationScoped
public class RealEstateBean implements Serializable {
    private List<PropertyBean> properties;
    private List<AgentBean> agents;
    private List<CustomerBean> customers;

    public RealEstateBean() {
        // Initialize with sample data
        properties = new ArrayList<>();
        agents = new ArrayList<>();
        customers = new ArrayList<>();

        // Add sample data
        properties.add(new PropertyBean(1L, "Luxury Villa", "Beautiful luxury villa with pool", "Villa", 500000.0,
                "Mumbai", 4, 3, 2500.0, true));
        properties.add(new PropertyBean(2L, "Modern Apartment", "City center apartment", "Apartment", 200000.0, "Delhi",
                2, 2, 1200.0, true));

        agents.add(new AgentBean(1L, "John Doe", "john@example.com", "123-456-7890", "Luxury Properties"));
        agents.add(new AgentBean(2L, "Jane Smith", "jane@example.com", "123-456-7891", "Commercial Properties"));

        customers.add(new CustomerBean(1L, "Alice Brown", "alice@example.com", "123-456-7892", "Villas"));
        customers.add(new CustomerBean(2L, "Bob Wilson", "bob@example.com", "123-456-7893", "Apartments"));
    }

    // Getters
    public List<PropertyBean> getProperties() {
        return properties;
    }

    public List<AgentBean> getAgents() {
        return agents;
    }

    public List<CustomerBean> getCustomers() {
        return customers;
    }
}
