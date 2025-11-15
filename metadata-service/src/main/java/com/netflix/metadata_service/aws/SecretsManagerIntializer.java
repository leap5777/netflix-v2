package com.netflix.metadata_service.aws;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClientBuilder;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueResponse;

import java.util.HashMap;
import java.util.Map;

public class SecretsManagerIntializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        ConfigurableEnvironment environment = applicationContext.getEnvironment();
        String secretName =  environment.getProperty("AWS_SECRET_NAME");
        if (secretName == null || secretName.isBlank()) {
            return;
        }
        try{
            String region =  environment.getProperty("AWS_REGION");
            SecretsManagerClientBuilder builder = SecretsManagerClient.builder()
                    .credentialsProvider(DefaultCredentialsProvider.create());
            if(region != null && !region.isBlank()){
                builder.region(Region.of(region));
            }
            SecretsManagerClient secretsManagerClient = builder.build();

            GetSecretValueRequest getSecretValueRequest = GetSecretValueRequest.builder().secretId(secretName).build();
            GetSecretValueResponse getSecretValueResponse = secretsManagerClient.getSecretValue(getSecretValueRequest);
            String secretString = getSecretValueResponse.secretString();

            Map<String,Object> map;
            if(secretString!=null && secretString.trim().startsWith("{")){
                map = objectMapper.readValue(secretString,new  TypeReference<Map<String,Object>>(){});
            }
            else{
                map = new HashMap<>();
                map.put("secret.value",secretString);
            }

            MapPropertySource ps =  new MapPropertySource("awsSecretManager-"+secretName,map);
            environment.getPropertySources().addFirst(ps);

            secretsManagerClient.close();
        }catch(Exception e){
            System.err.println("Could not load secrets from AWS Secrets Manager: " + e.getMessage());
        }
    }
}
