package com.csys.template.config;

import java.io.IOException;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.session.web.http.HeaderHttpSessionIdResolver;
import org.springframework.session.web.http.HttpSessionIdResolver;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import org.springframework.security.web.savedrequest.NullRequestCache;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.core.env.Environment;

import org.springframework.session.data.redis.config.annotation.web.http.EnableRedisHttpSession;
import org.springframework.session.web.http.CookieSerializer;
import org.springframework.session.web.http.DefaultCookieSerializer;
import org.springframework.web.context.request.RequestContextHolder;

import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

/**
 * Configure l'authentification et les sessions HTTP pour les profils dev et test.
 *
 * <p>Le formulaire envoie les identifiants à {@code /login}; après connexion,
 * le jeton de session {@code x-auth-token} permet au frontend séparé de
 * réutiliser cette session auprès de l'API.</p>
 */
@Configuration
@EnableWebSecurity
@Profile({"dev","test"})
@EnableGlobalMethodSecurity(prePostEnabled = true)
@EnableRedisHttpSession
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    /** Service qui charge un compte et ses informations de connexion. */
    @Autowired
    UserDetailsService userDetailsService;

    /** Environnement Spring injecté, conservé pour les propriétés de configuration. */
    private final Environment env;
    /**
     * Construit la configuration de sécurité avec l'environnement Spring.
     *
     * @param env propriétés et profils actifs de l'application
     */
    public SecurityConfig(Environment env) {
        this.env = env;
    }
    /**
     * Branche le service métier des utilisateurs sur le mécanisme
     * d'authentification de Spring Security.
     *
     * @param auth gestionnaire de configuration de l'authentification
     * @throws Exception si la configuration du fournisseur échoue
     */
    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService);
    }

    /**
     * Configure les routes d'authentification, de déconnexion et les réponses
     * adaptées au frontend.
     *
     * @param http constructeur de la chaîne de filtres HTTP Spring Security
     * @throws Exception si la chaîne de sécurité ne peut pas être configurée
     */
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.cors().and().csrf().disable();
        http.authorizeRequests()
                .antMatchers("/", "/index.html", "/app.js", "/styles.css", "/logo.png",
                        "/logo-icon.png", "/exemple-extrait-bancaire.csv",
                        "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                .anyRequest().authenticated()
                .and()
                .formLogin().loginProcessingUrl("/login").loginPage("/index.html").permitAll().successHandler(new AuthenticationSuccessHandler() {
            /**
             * Renvoie l'identifiant de session après une authentification réussie;
             * le frontend le conserve pour ses prochains appels API.
             */
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                                Authentication authentication) throws IOException, ServletException {
                response.setContentType("text/html");
                String sessionId = RequestContextHolder.currentRequestAttributes().getSessionId();
                response.getWriter().print(sessionId);
            }
        });
        http.headers().frameOptions().disable();
        http.formLogin().failureHandler(new AuthenticationFailureHandler() {
            /**
             * Signale un échec d'identifiants avec le statut HTTP 401 attendu
             * par le formulaire de connexion.
             */
            @Override
            public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
                                                AuthenticationException arg2) throws IOException, ServletException {
                response.setStatus(401);
            }
        });
        http.logout().logoutUrl("/logout").logoutSuccessHandler(new LogoutSuccessHandler() {
            /**
             * Confirme la déconnexion avec un statut HTTP 200.
             */
            @Override
            public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication a) throws IOException, ServletException {
                response.setStatus(200);
            }
        });
        http.requestCache()
                .requestCache(new NullRequestCache());
    }

    /**
     * Indique à Spring Session de transporter l'identifiant de session dans
     * l'en-tête {@code X-Auth-Token}.
     *
     * @return résolveur d'identifiant de session par en-tête
     */
    @Bean
    public HttpSessionIdResolver httpSessionIdResolver() {
        return HeaderHttpSessionIdResolver.xAuthToken();
    }

    /**
     * Définit les origines, méthodes et en-têtes HTTP autorisés pour les appels
     * du frontend hébergé séparément.
     *
     * @return configuration CORS appliquée à toutes les routes
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("authorization", "content-type", "x-auth-token"));
        configuration.setExposedHeaders(Arrays.asList("x-auth-token"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    /**
     * Configure le nom et le chemin du cookie de session utilisé par Spring Session.
     *
     * @return sérialiseur des cookies de session
     */
    @Bean
    public CookieSerializer cookieSerializer() {
        DefaultCookieSerializer serializer = new DefaultCookieSerializer();
        serializer.setCookieName("x-auth-token");
        serializer.setCookiePath("/");
        serializer.setDomainNamePattern("^.+?\\.(\\w+\\.[a-z]+)$");
        return serializer;
    }

    /**
     * Fournit à la classe de configuration le service de détails des comptes
     * chargé par Spring.
     *
     * @return service qui recherche les utilisateurs et leurs autorités
     */
    @Override
    protected UserDetailsService userDetailsService() {
        return userDetailsService;
    }
}
