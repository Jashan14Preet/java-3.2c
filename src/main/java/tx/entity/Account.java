package java.tx.entity;
import javax.persistence.*;
@Entity
@Table(name="Account")
public class Account {
  @Id
  private String id;
  private double balance;
  public Account(){}
  public Account(String id,double bal){ this.id=id; this.balance=bal; }
  public String getId(){ return id; }
  public double getBalance(){ return balance; }
  public void setBalance(double b){ balance=b; }
}
