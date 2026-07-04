package com.example.employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration
{
@Autowired
UserDetailsService userDetailsService;
@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity){
    httpSecurity.csrf(a->a.disable())
            .authorizeHttpRequests(b->b.anyRequest().authenticated())
            .formLogin(Customizer.withDefaults())
            .httpBasic(Customizer.withDefaults());
    return httpSecurity.build();
}
    @Bean
    public UserDetailsService userDetailsService() throws Exception //inbuilt interface , and method name
    {
        UserDetails userDetails1 = User
                .withDefaultPasswordEncoder()
                .username("Bhargavi")
                .password("Bhargavi@2424")
                .roles("admin")
                .build();
        UserDetails userDetails2 = User
                .withDefaultPasswordEncoder()
                .username("Rakesh")
                .password("Rakesh@2927")
                .roles("user")
                .build();
        return new InMemoryUserDetailsManager(userDetails1, userDetails2);//new object for class->Inmemory.....
    }
    @Bean
    public AuthenticationProvider authenticationProvider()
    {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        return provider;

    }
}
