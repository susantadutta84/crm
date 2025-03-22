package site.easy.to.build.crm.service.database;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class DataResetService {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void reinitializeData() {
        jdbcTemplate.execute("DELETE FROM employee");
        jdbcTemplate.execute("DELETE FROM google_drive_file");
        jdbcTemplate.execute("DELETE FROM file");
        jdbcTemplate.execute("DELETE FROM contract_settings");
        jdbcTemplate.execute("DELETE FROM trigger_contract");
        jdbcTemplate.execute("DELETE FROM lead_action");
        jdbcTemplate.execute("DELETE FROM lead_settings");
        jdbcTemplate.execute("DELETE FROM trigger_lead");
        jdbcTemplate.execute("DELETE FROM ticket_settings");
        jdbcTemplate.execute("DELETE FROM trigger_ticket");
        jdbcTemplate.execute("DELETE FROM email_template");
        jdbcTemplate.execute("DELETE FROM customer");
        jdbcTemplate.execute("DELETE FROM customer_login_info");

        System.out.println("// DATA REINITIALIZED //");
    }
}
