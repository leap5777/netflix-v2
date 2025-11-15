package com.netflix.metadata_service;

import com.netflix.metadata_service.aws.SecretsManagerIntializer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MetadataServiceApplication {

	public static void main(String[] args) {
        SpringApplication app = new SpringApplication(MetadataServiceApplication.class);
        app.addInitializers(new SecretsManagerIntializer());
        app.run(args);
	}

}
