package com.example.demo.service;

import com.example.demo.model.Owner;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.OwnerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OwnerService {
    private final OwnerRepository repo;
    public OwnerService(OwnerRepository repo) { this.repo = repo; }
    public List<Owner> getAll() { return repo.findAll(); }
    public Owner getById(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Owner", id)); }
    public Owner save(Owner o) { return repo.save(o); }
    public Owner update(Long id, Owner updated) {
        return repo.findById(id).map(o -> { o.setName(updated.getName()); o.setEmail(updated.getEmail()); return repo.save(o); })
                .orElseThrow(() -> new ResourceNotFoundException("Owner", id));
    }
    public void delete(Long id) { if (!repo.existsById(id)) throw new ResourceNotFoundException("Owner", id); repo.deleteById(id); }
}
