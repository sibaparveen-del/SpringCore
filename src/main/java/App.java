import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
	
	public static void main(String[] args) {
		
		ApplicationContext ioc  = new ClassPathXmlApplicationContext("ApplicationConfig.xml");
		
	     Car s1 = ioc.getBean(Car.class);
	     s1.drive();
	}
}
