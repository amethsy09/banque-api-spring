package sn.l3gl.banque.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class BanqueApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BanqueApiApplication.class, args);
	}

}
