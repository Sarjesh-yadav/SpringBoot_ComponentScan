package in.sarjesh;

import in.sarjesh.security.AppSecurity;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan( basePackages = { "in.sarjesh","com.wallmart"}) // Customize component scan
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}


}
