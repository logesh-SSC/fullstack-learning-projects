package com.logesh.spring_sec_demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.logesh.spring_sec_demo.filter.JwtFilter;
import com.logesh.spring_sec_demo.service.UserDetService;

// import org.springframework.security.core.userdetails.User;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.provisioning.InMemoryUserDetailsManager;
// import org.springframework.security.config.annotation.authentication.configurers.userdetails.DaoAuthenticationConfigurer;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
    private UserDetService userDetailsService;

    @Autowired
    private JwtFilter jwtFilter;



    @Bean
    public AuthenticationProvider authProv()
    {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        // provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance()); //For Check with Plain Text Match
        provider.setPasswordEncoder(new BCryptPasswordEncoder(10)); //For Check with Decode with Given Strength

        return provider;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {
        http
            .csrf(customizer-> customizer.disable())        //To Disable CSRF Token Accept work
            .authorizeHttpRequests(request -> request.requestMatchers("/register", "/login")//To Permit All Request for Register API without Authentication
                                                     .permitAll().anyRequest() //To Check Any Request for Authentication then Proceed
                                                     .authenticated()) //To checkany request for authentication then proceed
            .httpBasic(Customizer.withDefaults())   //ask for basic form before load request if it not aunthenticated
            .sessionManagement(session->
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) //make session stateless to update new session
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            ; 
        return http.build();
    } 

    @Bean
    public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception
    {
        return config.getAuthenticationManager();
    }

    // @Bean
    // public UserDetailsService userDetailsService()
    // {
    //     UserDetails credUser = User.withDefaultPasswordEncoder().username("User").password("1234").roles("USER").build();
    //     UserDetails credAdmin = User.withDefaultPasswordEncoder().username("Admin").password("1111").roles("ADMIN").build();
    //     return new InMemoryUserDetailsManager(credUser, credAdmin);
    // }
}
