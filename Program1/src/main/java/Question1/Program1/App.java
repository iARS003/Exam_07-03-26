package Question1.Program1;

import java.time.LocalDate;

import Question1.Program1.modules.Customer;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import Question1.Program1.modules.Order;

public class App 
{
	public static void main(String[] args) 
	{
	    EntityManagerFactory emf = Persistence.createEntityManagerFactory("exam_07-03-26");
	    EntityManager em =emf.createEntityManager();
	    EntityTransaction et = em.getTransaction();

	    et.begin();

	    Customer c =new Customer(1,"Abc","abc@gmail.com","Male",123456, LocalDate.of(2026, 3, 7));
	    Order o = new Order(101,"112233","IPhone",150,150000,LocalDate.of(2026,2,25));

	    em.persist(c);
	    et.commit();
	}
}
