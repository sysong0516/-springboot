package com.example.board.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		//addPathPatterns로 "/"에 접속할때마다 로그인여부를 확인한다
		registry.addInterceptor(new AuthInterceptor())
			.addPathPatterns("/")
			.addPathPatterns("/auth/info");
	}
	
}
