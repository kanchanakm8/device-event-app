package com.example.deviceservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
//@EmbeddedKafka(partitions = 1, topics = {"device-events"})
public class DeviceserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DeviceserviceApplication.class, args);
	}

}
