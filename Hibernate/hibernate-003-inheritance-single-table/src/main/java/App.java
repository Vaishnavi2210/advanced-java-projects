import com.itshaala.ContractEmployee;
import com.itshaala.Employee;
import com.itshaala.FullTimeEmployee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        Employee emp = new Employee();
        emp.setName("Bhushan");

        FullTimeEmployee fte = new FullTimeEmployee();
        fte.setName("Vaishnavi");
        fte.setSalary(65000);

        ContractEmployee cte = new ContractEmployee();
        cte.setName("Gayatri");
        cte.setInvoiceAmount(50000);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(emp); //save
        session.persist(fte); //save
        session.persist(cte); //save

        transaction.commit();
        session.close();
        sessionFactory.close();
        System.out.println("employee objects saved");



    }
}
