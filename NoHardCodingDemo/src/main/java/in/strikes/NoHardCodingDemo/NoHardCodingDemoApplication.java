package in.strikes.NoHardCodingDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class NoHardCodingDemoApplication {

	public static void main(String[] args) {
		ApplicationContext context =
				SpringApplication.run(NoHardCodingDemoApplication.class, args);

//		   PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);

//		   paymentGateway.setType("googlePay");

//		System.out.println(paymentGateway.getType());
//		System.out.println(paymentGateway.getRetryCount());
//		System.out.println(paymentGateway.getTimeout());
//		System.out.println(paymentGateway.isEnable());

//paymentGateway.print();


	}

}
// application.properties