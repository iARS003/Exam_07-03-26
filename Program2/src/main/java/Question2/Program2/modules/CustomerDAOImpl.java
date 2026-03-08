package Question2.Program2.modules;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class CustomerDAOImpl 
{
    private EntityManager em;
    public CustomerDAOImpl(EntityManager em) 
    {
        this.em = em;
    }

	public void insertCustomer(Customer customer) 
	{
		EntityTransaction et = em.getTransaction();
	    et.begin();
	    em.persist(customer);
	    et.commit();
	}

	public void updateCustomer(Customer customer) 
	{
		EntityTransaction et = em.getTransaction();
	    et.begin();
	    em.merge(customer);
	    et.commit();
	}

	public void deleteCustomer(int id) 
	{
	    	EntityTransaction et = em.getTransaction();
        et.begin();
	    Customer c = em.find(Customer.class, id);
		if (c != null) 
		{
			em.remove(c);
		}
	        et.commit();
    }

	public Customer fetchCustomerById(int id) 
	{
        return em.find(Customer.class, id);
	}

    public List<Customer> fetchAllCustomers() 
    {
        return em.createQuery("from Customer", Customer.class).getResultList();
    }
}

