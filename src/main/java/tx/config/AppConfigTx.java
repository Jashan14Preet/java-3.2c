package java.tx.config;
import java.util.Properties;
import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.*;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.orm.hibernate5.HibernateTransactionManager;

@Configuration
@ComponentScan(basePackages = "com.miniproject.tx")
@EnableTransactionManagement
public class AppConfigTx {
  @Bean
  public DataSource dataSource(){
    BasicDataSource ds = new BasicDataSource();
    ds.setUrl("jdbc:mysql://localhost:3306/testdb?useSSL=false&serverTimezone=UTC");
    ds.setUsername("root"); ds.setPassword("password");
    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
    return ds;
  }
  @Bean
  public LocalSessionFactoryBean sessionFactory(){
    LocalSessionFactoryBean sf = new LocalSessionFactoryBean();
    sf.setDataSource(dataSource());
    sf.setPackagesToScan("com.miniproject.tx.entity");
    Properties props = new Properties();
    props.put("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
    props.put("hibernate.hbm2ddl.auto","update");
    props.put("hibernate.show_sql","true");
    sf.setHibernateProperties(props);
    return sf;
  }
  @Bean
  public HibernateTransactionManager txManager(SessionFactory sessionFactory){
    HibernateTransactionManager tm = new HibernateTransactionManager();
    tm.setSessionFactory(sessionFactory);
    return tm;
  }
}
