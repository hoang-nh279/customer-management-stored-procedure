package com.codegym.customermanagementstoredprocedure.repository;

import com.codegym.customermanagementstoredprocedure.model.Customer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Transactional
@Repository
public class CustomerRepository implements ICustomerRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public boolean saveWithStoredProcedure(Customer customer){
       String sql = "CALL Insert_Customer(:firstname, :lastname";
        Query query = entityManager.createNativeQuery(sql);
        query.setParameter("firstname", customer.getFirstName());
        query.setParameter("lastname", customer.getLastName());
        return query.executeUpdate() != 0;
    }
}
