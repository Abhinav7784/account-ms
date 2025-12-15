package com.eazybytes.accounts;

import com.eazybytes.accounts.dto.AccountContactInfoDto;
import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableFeignClients
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableConfigurationProperties(value = {AccountContactInfoDto.class})
@OpenAPIDefinition(
		info = @Info(
				title = "Account microservice REST API Documentation",
				description = "NowCach Bank Account microservice REST API documentation",
				version = "v1",
				contact = @Contact(

						name = "Abhinav Devkar",
						email = "abhi1290kar@abhi.com",
						url = "http://localhost:8080/api/create"
				),
				license = @License(

						name = "Apache 2.0",
						url = "http://localhost:8080/api/create"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "NowCach Bank Account microservice REST API documentation",
				url = "http://localhost:8080/api/create"
		)
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
