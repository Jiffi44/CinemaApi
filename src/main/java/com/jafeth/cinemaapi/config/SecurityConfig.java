package com.jafeth.cinemaapi.config;

import com.jafeth.cinemaapi.entity.AppUser;
import com.jafeth.cinemaapi.repository.AppUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean //Hämtar användare från databasen vid inloggning
    public UserDetailsService userDetailsService(AppUserRepository appUserRepository) {
        return username -> {
            AppUser appUser = appUserRepository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

            //Skapar Spring Security användare med username password och roll
            return new User(
                    appUser.getUsername(),
                    appUser.getPassword(),
                    java.util.List.of(new SimpleGrantedAuthority(appUser.getRole().name()))
            );
        };
    }

    //Bcrypt krypterat
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean // Bestämmer vilka endpoints olika roller får använd
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) //CSRF stängs av eftersom APIet används via Postman/REST
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers("/actuator/**").permitAll() // Actuator tillåts för dashboard

                        //Endpoints för user och admin
                        .requestMatchers(HttpMethod.GET, "/api/v1/movies").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/movies/*").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/screenings").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/tickets").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/tickets").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/bookings").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/bookings").hasAnyRole("USER", "ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/bookings/*").hasAnyRole("USER", "ADMIN")

                        //endpoints för bara admin
                        .requestMatchers(HttpMethod.GET, "/api/v1/customers").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/customers").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/customers/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/customers/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/customers/*/addresses").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/customers/*/addresses/*").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/v1/movies").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/movies/*").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/v1/rooms").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/v1/rooms/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/v1/rooms").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/v1/rooms/*").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/api/v1/screenings").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/screenings/*").hasRole("ADMIN")

                        .anyRequest().authenticated() //Alla andra requests kräver inloggning
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}