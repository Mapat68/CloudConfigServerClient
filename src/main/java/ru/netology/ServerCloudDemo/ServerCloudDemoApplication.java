package ru.netology.ServerCloudDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@EnableConfigServer
@SpringBootApplication
public class ServerCloudDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServerCloudDemoApplication.class, args);
	}

}
