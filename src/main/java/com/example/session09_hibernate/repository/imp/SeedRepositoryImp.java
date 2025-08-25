package com.example.session09_hibernate.repository.imp;

import com.example.session09_hibernate.model.Category;
import com.example.session09_hibernate.model.Seed;
import com.example.session09_hibernate.repository.SeedRepository;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;
@Repository
public class SeedRepositoryImp implements SeedRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Seed> getAllAndPagination(int page,int size,String searchName) {
        int offset = (page>0) ? (page-1)*size :0;
        String hql;
        if(searchName != null && !searchName.isEmpty()){
            hql = "from Seed s where s.seedName like :searchName";
            return entityManager.createQuery(hql, Seed.class)
                    .setParameter("searchName","%" + searchName+"%")
                    .setFirstResult(offset)
                    .setMaxResults(size)
                    .getResultList();

        }else {
            hql = "from Seed s";
            return entityManager.createQuery(hql,Seed.class)
                    .setFirstResult(offset)
                    .setMaxResults(size)
                    .getResultList();
        }
    }
    @Override
    public Long countAllSeed(String searchName) {
        String hql ;
        if (searchName != null && !searchName.isEmpty()) {
            hql = "select count(s) from Seed s where s.seedName like :searchName";
            return entityManager.createQuery(hql,Long.class)
                    .setParameter("searchName", "%"+searchName+"%" )
                    .getSingleResult();
        }else {
            hql = "select count(s) from Seed s ";
            return entityManager.createQuery(hql,Long.class)
                    .getSingleResult();
        }
    }
    @Override
    public Seed findSeedById(Long seedId) {
        return entityManager.find(Seed.class, seedId);
    }
    @Override
    @Transactional
    public boolean saveSeed(Seed seed) {
        try {
            entityManager.persist(seed);
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
    @Override
    @Transactional
    public boolean deleteSeed(Long seedId) {
        try{
            entityManager.remove(entityManager.find(Seed.class, seedId));
            return true;
        }catch (Exception e){
            e.printStackTrace();
        }
       return false;
    }
    @Override
    @Transactional
    public boolean updateSeed(Seed seed) {
        try{
            Seed existingSeed = entityManager.find(Seed.class, seed.getSeedId());
            if(existingSeed == null) return false;
            Category managedCategory = entityManager.find(Category.class, seed.getCatalog().getCatalogId());
            existingSeed.setSeedName(seed.getSeedName());
            existingSeed.setQuantity(seed.getQuantity());
            existingSeed.setCatalog(managedCategory);
           entityManager.merge(existingSeed);
           return true;
        }catch (Exception e){
            e.printStackTrace();
        }
       return false;
    }
    @Override
    public boolean existsBySeedName(String seedName) {
        try{
            Long count = entityManager.createQuery("select count(s) from Seed s where s.seedName = :seedName",
                    Long.class).setParameter("seedName", seedName)
                    .getSingleResult();
            return count > 0;
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }



}
