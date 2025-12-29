package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.MembershipType;
import com.examly.springapp.repository.MembershipTypeRepository;

@Service
public class MembershipTypeServiceImpl implements MembershipTypeService {

    @Autowired
    private MembershipTypeRepository repository;

    @Override
    public MembershipType createMembershipType(MembershipType type) {
        return repository.save(type);
    }

    @Override
    public MembershipType updateMembershipType(int id, MembershipType type) {
        type.setTypeId(id);
        return repository.save(type);
    }

    @Override
    public List<MembershipType> getAllMembershipTypes() {
        return repository.findAll();
    }

    @Override
    public MembershipType getMembershipTypeById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<MembershipType> getByName(String name) {
        return repository.findByTypeName(name);
    }

    @Override
    public List<MembershipType> getByPriceRange(double min, double max) {
        return repository.findByPriceRange(min, max);
    }

    @Override
    public List<MembershipType> getByPriceLessThan(double price) {
        return repository.findByPriceLessThan(price);
    }

    @Override
    public List<MembershipType> getByDurationGreaterThan(int duration) {
        return repository.findByDurationGreaterThan(duration);
    }
}
