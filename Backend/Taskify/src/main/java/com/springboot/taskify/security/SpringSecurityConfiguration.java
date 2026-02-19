package com.springboot.taskify.security;

import static org.springframework.security.config.Customizer.withDefaults;

import java.util.function.Function;

import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


// we put this as inactive
//@Configuration
public class SpringSecurityConfiguration {
   //LDAP or Database
   //In Memory
   //	InMemoryUserDetailsManager
   //	inMemoryUserDetailsManager(UserDetails... users)
	
	@Bean
	public InMemoryUserDetailsManager createUserDetailsManager() {
		    
		UserDetails userDetails1 = createNewUser("deepak", "palla");
		UserDetails userDetails2 = createNewUser("john", "adapa");
		
		return new InMemoryUserDetailsManager(userDetails1,userDetails2);
	}

	private UserDetails createNewUser(String username, String password) {
		Function<@Nullable String, @Nullable String> passwordEncoder
        =input ->passwordEncoder().encode(input);
        
		UserDetails userDetails = User.builder()
				                      .passwordEncoder(passwordEncoder)
				                      .username(username)
				                      .password(password)
				                      .roles("USER","ADMIN")
				                      .build();
		return userDetails;
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	//All URLs are protected
	//A login form is shown for unauthorized requests
	//CSRF disable
	//Frames
	
	
	//filter chain
	// authenticate all request
	//basic authentication
	//disabling csrf
	//stateless rest api
	
	@Bean
	public SecurityFilterChain filterchain(HttpSecurity http) throws Exception {
//	// Security code
//	 http.authorizeHttpRequests(
//			 auth->auth.anyRequest().authenticated())
//	 .formLogin(withDefaults())
//	 .csrf(csrf ->csrf.disable())
//	 .headers(headers ->headers.frameOptions(frame ->frame.disable()));
//	 
//	 return http.build(); 
	
		
		
		
		
//	// without Security code
//		 http
//         .csrf(csrf -> csrf.disable())
//         .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
//         .cors(cors -> {});
//     return http.build();
     
		
		
		
	// basic authenitication   
		http.authorizeHttpRequests(auth->
		        auth.requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()
				.anyRequest().authenticated());
		http.httpBasic(Customizer.withDefaults());
		
		http.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		http.csrf(csrf-> csrf.disable());
		
		return http.build();
     
	}
		

		
	
	
	
}
