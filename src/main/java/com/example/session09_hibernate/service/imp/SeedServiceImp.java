package com.example.session09_hibernate.service.imp;

import com.example.session09_hibernate.model.Seed;
import com.example.session09_hibernate.repository.SeedRepository;
import com.example.session09_hibernate.service.CategoryService;
import com.example.session09_hibernate.service.SeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SeedServiceImp implements SeedService {
    @Autowired
    private SeedRepository seedRepository;
    @Autowired
    private CategoryService categoryService;
    @Override
    public List<Seed> findAllSeed (int page,int size,String searchName){
        return seedRepository.getAllAndPagination(page,size,searchName);
    }
    @Override
    public Seed findSeedById (Long seedId){
        return seedRepository.findSeedById(seedId);
    }
    @Override
    public boolean saveSeed(Seed seed) {
        return seedRepository.saveSeed(seed);
    }
    @Override
    public boolean deleteSeed(Long seedId) {
        return seedRepository.deleteSeed(seedId);
    }
   @Override
    public boolean updateSeed(Seed seed) {
        return seedRepository.updateSeed(seed);
    }
    @Override
    public boolean existsBySeedName(String seedName) {
        return seedRepository.existsBySeedName(seedName);
    }
    @Override
    public Long countAllSeed(String searchName) {
        return  seedRepository.countAllSeed(searchName);
    }

}
