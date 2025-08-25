package com.example.session09_hibernate.repository.imp;

import com.example.session09_hibernate.model.Category;
import com.example.session09_hibernate.repository.CategoryRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public  class CategoryRepositoryImp implements CategoryRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<Category> findAll() {
        return entityManager.createQuery("from Category", Category.class).getResultList();
    }
    @Override
    public Category findById(int catalogId) {
        return entityManager.createQuery("from Category where catalogId=:id", Category.class)
                .setParameter("id", catalogId)
                .getSingleResult();
    }
//    @Override
//    @Transactional
//    public boolean save(Category category) {
//        try {
//            entityManager.persist(category);
//            return true;
//        } catch (Exception e){
//            e.printStackTrace();
//        }
//        return false;
//    }
//    @Override
//    @Transactional
//    public boolean update(Category category) {
//        try {
//            entityManager.merge(category);
//            return true;
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//        return false;
//    }
//    @Override
//    public boolean deleteById(int catalogId){
//        try {
//            Category category = findById(catalogId);
//            entityManager.remove(category);
//            return true;
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//        return false;
//    }

}
