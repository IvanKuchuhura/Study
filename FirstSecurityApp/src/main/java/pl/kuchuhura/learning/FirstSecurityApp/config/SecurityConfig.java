package pl.kuchuhura.learning.FirstSecurityApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder getPasswordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .formLogin(form -> form
                        .loginPage("/auth/login")

                        .loginProcessingUrl("/process_login")

                        .defaultSuccessUrl("/hello", true)

                        .failureUrl("/auth/login?error")


                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/login", "/process_login", "/auth/registration").permitAll()
                        .anyRequest().hasAnyRole("ADMIN", "USER")
                )


                .logout(logout -> logout

                        .logoutUrl("/logout")

                        .logoutSuccessUrl("/auth/login")

                );

        return http.build();
    }


}
