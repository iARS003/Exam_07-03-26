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
        CustomerDAOImpl customerDAO = new CustomerDAOImpl(em);
        OrderDAOImpl orderDAO = new OrderDAOImpl(em);

        Customer c = new Customer(1,"Abc","abc@gmail.com","Male",123456,LocalDate.of(2026,3,7));
        Order o = new Order(101,"112233","IPhone",1,150000,LocalDate.of(2026,2,25));
        c.setOrder(o);
        o.setCustomer(c);
        customerDAO.insertCustomer(c);

        Customer customer = customerDAO.fetchCustomerById(1);
        System.out.println(customer);

        List<Customer> list = customerDAO.fetchAllCustomers();
        list.forEach(System.out::println);

        o.setPrice(140000);
        orderDAO.updateOrder(o);

        Order order = orderDAO.fetchOrderById(101);
        System.out.println(order);

        customerDAO.deleteCustomer(1);
    }
}