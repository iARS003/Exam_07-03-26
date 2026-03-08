package Question4.Program4;

import Question4.Program4.modules.Customer;
import Question4.Program4.modules.CustomerDAOImpl;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App 
{
    public static void main(String[] args) 
    {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exam_07-03-26");
        EntityManager em = emf.createEntityManager();
        CustomerDAOImpl c_DAO = new CustomerDAOImpl(em);
        Customer c = c_DAO.fetchCustomer_Email("abc@gmail.com");
        System.out.println(c);

        em.close();
        emf.close();
    }
}
