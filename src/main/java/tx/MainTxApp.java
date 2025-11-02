package java.tx;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.miniproject.tx.config.AppConfigTx;
import com.miniproject.tx.service.BankService;
import com.miniproject.tx.dao.AccountDAO;
import com.miniproject.tx.entity.Account;

public class MainTxApp {
  public static void main(String[] args){
    AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfigTx.class);
    AccountDAO dao = ctx.getBean(AccountDAO.class);
    // ensure two accounts exist
    try { dao.save(new Account("A1",1000)); dao.save(new Account("A2",500)); } catch(Exception ignored){}
    BankService svc = ctx.getBean(BankService.class);
    try {
      svc.transfer("A1","A2",200);
      System.out.println("Transfer completed");
    } catch(Exception e) {
      System.out.println("Transfer failed: "+e.getMessage());
    } finally { ctx.close(); }
  }
}
