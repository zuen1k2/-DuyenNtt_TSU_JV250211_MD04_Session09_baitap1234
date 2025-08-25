package com.example.session09_hibernate.repository;

import com.example.session09_hibernate.model.Seed;

import java.util.List;

public interface SeedRepository {
    public List<Seed> getAllAndPagination(int page,int size, String searchName);
    public Long countAllSeed(String searchName);

   Seed findSeedById(Long seedId);
    boolean saveSeed(Seed seed);
    boolean deleteSeed(Long seedId);
    boolean updateSeed(Seed seed);
    boolean existsBySeedName(String seedName);
}
