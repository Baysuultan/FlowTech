package kz.flowai.service;

import kz.flowai.dto.LeadRequest;
import kz.flowai.model.Lead;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Простое in-memory хранилище заявок.
 * В проде это заменяется на JPA-репозиторий и настоящую БД (Postgres/MySQL) —
 * достаточно реализовать тот же интерфейс поверх Spring Data.
 */
@Service
public class LeadService {

    private final Map<String, Lead> leads = new ConcurrentHashMap<>();

    public Lead createLead(LeadRequest request) {
        Lead lead = new Lead(
                request.getName(),
                request.getPhone(),
                request.getCompany(),
                request.getMessage()
        );
        leads.put(lead.getId(), lead);
        return lead;
    }

    public List<Lead> findAll() {
        return leads.values().stream()
                .sorted(Comparator.comparing(Lead::getCreatedAt).reversed())
                .toList();
    }

    public Lead updateStatus(String id, Lead.LeadStatus status) {
        Lead lead = leads.get(id);
        if (lead == null) {
            return null;
        }
        lead.setStatus(status);
        return lead;
    }

    public Collection<Lead> all() {
        return leads.values();
    }
}
