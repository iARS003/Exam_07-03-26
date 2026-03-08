package Question2.Program2;

import Question2.Program2.modules.CustomerDAOImpl;
import Question2.Program2.modules.OrderDAOImpl;
import Question2.Program2.modules.Customer;
import Question2.Program2.modules.Order;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

public class App 
{
    public static void main(String[] args) 
    {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exam_07-03-26");
        EntityManager em = emf.createEntityManager();
        CustomerDAOImpl c_DAO = new CustomerDAOImpl(em);
        OrderDAOImpl o_DAO = new OrderDAOImpl(em);

        Customer c = new Customer(1,"Abc","abc@gmail.com","Male",123456,LocalDate.of(2026,3,7));
        Order o = new Order(101,"112233","IPhone",1,150000,LocalDate.of(2026,2,25));
        c.setOrder(o);
        o.setCustomer(c);
        c_DAO.insertCustomer(c);

        Customer customer = c_DAO.fetchCustomer_Id(1);
        System.out.println(customer);

        List<Customer> list = c_DAO.fetchCustomers();
        list.forEach(System.out::println);

        o.setPrice(140000);
        o_DAO.updateOrder(o);

        Order order = o_DAO.fetchOrder_Id(101);
        System.out.println(order);

        c_DAO.deleteCustomer(1);
    }
}