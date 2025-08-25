package com.example.session09_hibernate.service;

import com.example.session09_hibernate.model.Seed;

import java.util.List;

public interface SeedService {
    public List<Seed> findAllSeed(int page, int pageSize,String searchName);
public Long countAllSeed(String searchName);
    Seed findSeedById(Long seedId);
    boolean saveSeed(Seed seed);
   boolean updateSeed(Seed seed);
    boolean deleteSeed(Long seedId);
    boolean existsBySeedName(String seedName);

}
