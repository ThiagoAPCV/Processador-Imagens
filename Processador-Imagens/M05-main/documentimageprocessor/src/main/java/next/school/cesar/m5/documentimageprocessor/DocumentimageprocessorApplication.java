package next.school.cesar.m5.documentimageprocessor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class DocumentimageprocessorApplication {

	public static void main(String[] args) {
		SpringApplication.run(DocumentimageprocessorApplication.class, args);
	}

}
