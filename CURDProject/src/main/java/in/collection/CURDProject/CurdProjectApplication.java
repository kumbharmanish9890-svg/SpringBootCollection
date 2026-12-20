package in.collection.CURDProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

import javax.sql.DataSource;

@SpringBootApplication
public class CurdProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(CurdProjectApplication.class, args);
	}

}
