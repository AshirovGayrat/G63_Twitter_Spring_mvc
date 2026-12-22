package uz.pdp.config.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import uz.pdp.dao.AuthUserDao;
import uz.pdp.entity.AuthUser;

import java.util.Optional;

@Component
public class CustomUserDetailsService implements UserDetailsService {

    private final AuthUserDao authUserDao;

    public CustomUserDetailsService(AuthUserDao authUserDao) {
        this.authUserDao = authUserDao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<AuthUser> optional = authUserDao.findByUsername(username);
        AuthUser authUser = optional.orElseThrow(() -> new UsernameNotFoundException("Username not found"));
        return new CustomUser( authUser );
    }


}
