package co.edu.cun.tienda.tienda.application.RestClient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${external.api.persons.base-url}")
    private String personsBaseUrl;

    @Bean
    public RestClient personsRestClient() {
        return RestClient.builder()
                .baseUrl(personsBaseUrl)
                .build();
    }
}
