package co.edu.unicauca.distribuidos.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ProyectoApiRestClienteApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoApiRestClienteApplication.class, args);
	}

}
