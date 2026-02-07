package uz.pdp.demo;

import uz.pdp.demo.dto.MailingConfigDTO;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(
		MailingConfigDTO.class
)

public class SpringBotDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBotDemoApplication.class, args);
	}

}
