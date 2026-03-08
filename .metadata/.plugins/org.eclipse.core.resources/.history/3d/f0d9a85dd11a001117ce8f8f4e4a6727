package Question2.Program2.modules;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class OrderDAOImpl 
{
    private EntityManager em;
    public OrderDAOImpl(EntityManager em) 
    {
        this.em = em;
    }

    public void updateOrder(Order order) 
    {
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.merge(order);
        et.commit();
    }

    public Order fetchOrderById(int id) 
    {
        return em.find(Order.class, id);
    }
}
