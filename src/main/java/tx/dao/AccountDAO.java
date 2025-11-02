package java.tx.dao;
import com.miniproject.tx.entity.Account;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;
@Repository
public class AccountDAO {
  @Autowired private SessionFactory sessionFactory;
  public Account find(String id){ return sessionFactory.getCurrentSession().get(Account.class, id); }
  public void update(Account a){ sessionFactory.getCurrentSession().update(a); }
  public void save(Account a){ sessionFactory.getCurrentSession().save(a); }
}
