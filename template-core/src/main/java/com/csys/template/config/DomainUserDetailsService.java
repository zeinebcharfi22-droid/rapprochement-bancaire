package com.csys.template.config;

import com.csys.template.domain.User;
import com.csys.template.repository.UserRepository;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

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

    /** Dépôt utilisé pour retrouver le compte associé au login. */
    private final UserRepository userRepository;

    /**
     * Crée le service d'authentification avec le dépôt des comptes.
     *
     * @param userRepository dépôt permettant de retrouver un utilisateur par login
     */
    public DomainUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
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
    @Transactional
    public UserDetails loadUserByUsername(final String login) {
//        final User.UserBuilder userBuilder = User.builder().passwordEncoder(encoder::encode);
        log.error("Authenticating {}", login);
        String lowercaseLogin = login.toLowerCase(Locale.ENGLISH);
        Optional<User> userFromDatabase = userRepository
                .findOneByUsername(lowercaseLogin);

        return userFromDatabase.map(user -> {
            String mdpe = new BCryptPasswordEncoder().encode(user.getPassword());
            List<GrantedAuthority> grantedAuthorities = java.util.Arrays.asList(new SimpleGrantedAuthority("template-core"));
            return new org.springframework.security.core.userdetails.User(lowercaseLogin,"{bcrypt}"+mdpe,
                    grantedAuthorities);
        }).orElseThrow(
                () -> new UsernameNotFoundException("User " + lowercaseLogin + " was not found in the " + "database"));
    }
}
