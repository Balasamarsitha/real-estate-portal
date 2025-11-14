package com.example.service;

import java.util.List;

import com.example.dao.AgentDAO;
import com.example.model.Agent;

public class AgentService {
    private AgentDAO dao = new AgentDAO();

    public void addAgent(Agent agent) {
        dao.save(agent);
    }

    public List<Agent> getAgents() {
        return dao.getAll();
    }
}
