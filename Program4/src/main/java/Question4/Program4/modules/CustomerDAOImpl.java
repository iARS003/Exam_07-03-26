package Question4.Program4.modules;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class CustomerDAOImpl 
{
    private EntityManager em;
    public CustomerDAOImpl(EntityManager em) 
    {
        this.em = em;
    }
    public Customer fetchCustomerByEmail(String email) 
    {
        TypedQuery<Customer> query = em.createQuery("SELECT c FROM Customer c WHERE c.email = :email", Customer.class);
        query.setParameter("email", email);
        return query.getSingleResult();
    }
}
