package in.collection.springPropertiesEx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringPropertiesExApplication {

	public static void main(String[] args) {

		ApplicationContext context =  SpringApplication.run(SpringPropertiesExApplication.class, args);

		payGetWay pay = context.getBean(payGetWay.class);

		System.out.println(pay.getType());
		System.out.println(pay.getRetryCount());
		System.out.println(pay.isEnabled());
		System.out.println(pay.getTimeOut());
	}

}
