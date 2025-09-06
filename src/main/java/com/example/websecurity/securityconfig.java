package com.example.websecurity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.service.userservices;


@EnableWebSecurity
@Configuration
public class securityconfig  {
	
	@Autowired
	userservices userservices;
	
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}
	
	
	@Bean
	public SecurityFilterChain security(HttpSecurity http) throws Exception {
		http.csrf(e->e.disable())
								 .authorizeHttpRequests(
										 auth->auth
										
										 .requestMatchers("/user/**").hasRole("User")
										 .requestMatchers("/**").permitAll()
										 .anyRequest().authenticated()
										 )
								 .httpBasic(Customizer.withDefaults())
								 .formLogin(form->form
										    .loginPage("/loginpage")   
										    .loginProcessingUrl("/loginuserdata")
										    .defaultSuccessUrl("/user/note")          
										    .permitAll()
										 )
								 .logout(
										 log->log
										 .logoutSuccessUrl("/loginpage")
										 );
								 
		
		return http.build();
	}
	
	
}
