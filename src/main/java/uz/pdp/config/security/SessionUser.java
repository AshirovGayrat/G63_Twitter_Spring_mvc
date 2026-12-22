package uz.pdp.config.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import uz.pdp.entity.AuthUser;

@Component
public class SessionUser {

    public AuthUser getCurrentUser() {
        SecurityContext context = SecurityContextHolder.getContext();
        Authentication authentication = context.getAuthentication();
        if ( authentication != null && authentication.getPrincipal() instanceof CustomUser customUser) {
            return customUser.getAuthUser();
        }
        return null;
    }

}
