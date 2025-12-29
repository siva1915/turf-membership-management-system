package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.MembershipType;

public interface MembershipTypeService {

    MembershipType createMembershipType(MembershipType type);
    MembershipType updateMembershipType(int id, MembershipType type);

    List<MembershipType> getAllMembershipTypes();
    MembershipType getMembershipTypeById(int id);

    List<MembershipType> getByName(String name);
    List<MembershipType> getByPriceRange(double min, double max);
    List<MembershipType> getByPriceLessThan(double price);
    List<MembershipType> getByDurationGreaterThan(int duration);
}
