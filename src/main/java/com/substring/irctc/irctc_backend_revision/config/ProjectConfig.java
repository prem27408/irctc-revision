package com.substring.irctc.irctc_backend_revision.config;

import com.substring.irctc.irctc_backend_revision.interceptors.MyCustomInterceptors;
import com.substring.irctc.irctc_backend_revision.interceptors.TimeLoggerInterceptors;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ProjectConfig implements WebMvcConfigurer {

    @Autowired
    private MyCustomInterceptors myCustomInterceptors;

    @Autowired
    private TimeLoggerInterceptors timeLoggerInterceptors;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(timeLoggerInterceptors).addPathPatterns("/trains/**","/stations/**");
//                .excludePathPatterns("/trains/list");
    }

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    @Bean
    public OpenAPI openAPI(){
        return new OpenAPI()
                .info(
                        new Info()
                                .title("IRCTC API")
                                .version("1.0.0")
                                .description("API documentation for IRCTC project")
                                .termsOfService("http://www.irctc.co.in/terms-of-service")
                                .contact(new io.swagger.v3.oas.models.info.Contact()
                                        .name("IRCTC support")
                                        .url("http://www/irctc.co.in/contact-us")
                                        .email("abc@gmail.com")
                ))
        ;
    }
}
