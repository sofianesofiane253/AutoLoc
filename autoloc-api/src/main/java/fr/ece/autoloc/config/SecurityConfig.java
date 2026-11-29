
/*package fr.ece.autoloc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/",
                                "/login",
                                "/register",
                                "/vehicules",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/api/public/**"
                        ).permitAll()

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/vehicules/**"
                        ).permitAll()

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/register"
                        ).permitAll()

                        .requestMatchers(
                                "/admin/**",
                                "/api/admin/**",
                                "/api/clients/**",
                                "/api/reservations/**",
                                "/api/paiements/**",
                                "/api/contrats/**",
                                "/api/employes/**",
                                "/api/agences/**",
                                "/agences/**",
                                "/employes/**"
                        ).hasRole("ADMIN")

                        .requestMatchers("/user/**").hasRole("USER")

                        .requestMatchers("/api/**")
                        .hasAnyRole("USER", "ADMIN")

                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )

                .csrf(csrf ->
                        csrf.ignoringRequestMatchers("/api/**")
                );

        return http.build();
    }
}*/


package fr.ece.autoloc.config;

import fr.ece.autoloc.service.AutolocUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(
            AutolocUserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            DaoAuthenticationProvider authenticationProvider)
            throws Exception {

        http.authenticationProvider(authenticationProvider);

        http.authorizeHttpRequests(auth -> auth

                // Pages accessibles sans connexion
                .requestMatchers(
                        "/",
                        "/login",
                        "/register",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/error",
                        "/actuator/health"
                ).permitAll()

                // Catalogue public
                .requestMatchers(
                        HttpMethod.GET,
                        "/vehicules",
                        "/vehicules/**"
                ).permitAll()

                // Pages administrateur
                .requestMatchers(
                        "/admin/**",
                        "/agences/**",
                        "/employes/**"
                ).hasRole("ADMIN")

                // Pages client
                .requestMatchers(
                        "/user/**",
                        "/mes-reservations/**",
                        "/reservation/**",
                        "/profil/**"
                ).hasRole("USER")

                // API d'administration
                .requestMatchers(
                        "/api/admin/**",
                        "/api/clients/**",
                        "/api/reservations/**",
                        "/api/paiements/**",
                        "/api/contrats/**",
                        "/api/employes/**",
                        "/api/agences/**"
                ).hasRole("ADMIN")

                // API d'authentification publique
                .requestMatchers(
                        HttpMethod.POST,
                        "/api/auth/register"
                ).permitAll()

                // Autres routes API : utilisateur connecté
                .requestMatchers("/api/**").authenticated()

                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/login")
                .usernameParameter("username")
                .passwordParameter("password")
                .defaultSuccessUrl("/dashboard", true)
                .failureUrl("/login?error")
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        );

        // On conserve la protection CSRF pour les formulaires Thymeleaf.
        // Les API devront être utilisées avec une authentification adaptée.
        return http.build();
    }
}

