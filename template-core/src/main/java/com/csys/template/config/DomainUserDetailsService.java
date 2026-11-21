package com.csys.template.config;

import java.util.List;
import java.util.Locale;
import org.springframework.jdbc.core.JdbcTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
/**
 * Recherche un compte dans le dépôt et le convertit au format attendu par
 * Spring Security lors de la connexion.
 */
@Component("userDetailsService")
public class DomainUserDetailsService implements UserDetailsService {

    /** Journal des recherches de comptes déclenchées par l'authentification. */
    private final Logger log = LoggerFactory.getLogger(DomainUserDetailsService.class);

    private static final String ACCOUNT_QUERY =
            "SELECT [password] FROM dbo.[Access Control] "
            + "WHERE LOWER(LTRIM(RTRIM([username]))) = ?";

    private final JdbcTemplate jdbc;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * Crée le service d'authentification avec l'accès JDBC à la table des comptes.
     *
     * @param jdbc accès SQL à la base de données
     */
    public DomainUserDetailsService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    /**
     * Charge un compte par login normalisé en minuscules et construit les
     * informations d'identification utilisées par Spring Security.
     *
     * @param login nom d'utilisateur saisi sur le formulaire
     * @return identité Spring Security et autorité associées au compte
     * @throws UsernameNotFoundException si le login n'existe pas
     */
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(final String login) {
        String normalizedLogin = login == null ? "" : login.trim().toLowerCase(Locale.ENGLISH);
        if (normalizedLogin.isEmpty()) {
            throw new UsernameNotFoundException("Username is required.");
        }

        log.debug("Authenticating {}", normalizedLogin);
        List<String> passwords = jdbc.query(
                ACCOUNT_QUERY,
                (resultSet, rowNumber) -> resultSet.getString("password"),
                normalizedLogin);
        if (passwords.isEmpty() || passwords.get(0) == null) {
            throw new UsernameNotFoundException("User " + normalizedLogin + " was not found.");
        }
        if (passwords.size() > 1) {
            throw new IllegalStateException("Duplicate account rows for " + normalizedLogin + ".");
        }

        String storedPassword = passwords.get(0);
        String encodedPassword = storedPassword.startsWith("{")
                ? storedPassword
                : "{bcrypt}" + passwordEncoder.encode(storedPassword);
        List<GrantedAuthority> grantedAuthorities = java.util.Arrays.asList(
                new SimpleGrantedAuthority("template-core"));
        return new org.springframework.security.core.userdetails.User(
                normalizedLogin, encodedPassword, grantedAuthorities);
    }
}
