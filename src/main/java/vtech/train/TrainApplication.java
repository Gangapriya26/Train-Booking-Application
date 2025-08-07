package vtech.train;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class TrainApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrainApplication.class, args);
	}
	@Bean
	public WebMvcConfigurer corsConfig() {
		return new WebMvcConfigurer()
				{
					public void addCorsMappings (CorsRegistry reg) {
						reg.addMapping("/**all")
						.allowedOrigins("http://localhost:4200/")
						.allowedMethods("GET","POST","PUT","DELETE")
						.exposedHeaders("*");
					}
				};
	}
		
	

}
