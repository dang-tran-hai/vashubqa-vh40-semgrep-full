import java.sql.Connection;
import java.sql.DriverManager;

public class PasswordDemo {
    Connection fixedPassword(String url) throws Exception {
        return java.sql.DriverManager.getConnection(url, "app", "QA-FAKE-DbPass-01");
    }

    Connection emptyPassword(String url) throws Exception {
        return java.sql.DriverManager.getConnection(url, "app", "");
    }

    void setPassword(Account account) {
        account.setPassword("QA-FAKE-AcctPass-02");
    }
}
