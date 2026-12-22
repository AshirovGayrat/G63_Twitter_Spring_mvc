package uz.pdp.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import uz.pdp.dao.AuthUserDao;
import uz.pdp.dto.RegisterDTO;
import uz.pdp.entity.AuthUser;
import uz.pdp.enums.Role;
import uz.pdp.enums.Status;
import uz.pdp.exceptions.UsernameAlreadyExistsException;

import java.util.Optional;

@Component
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final AuthUserDao authUserDao;

    public AuthService(PasswordEncoder passwordEncoder, AuthUserDao authUserDao) {
        this.passwordEncoder = passwordEncoder;
        this.authUserDao = authUserDao;
    }

    public void register(RegisterDTO dto) {

        Optional<AuthUser> optional = authUserDao.findByUsername(dto.getUsername());
        if ( optional.isPresent() ) {
            throw new UsernameAlreadyExistsException("Username is already in use");
        }

        AuthUser authUser = new AuthUser();
        authUser.setFullName(dto.getFullName());
        authUser.setUsername(dto.getUsername());
        authUser.setPassword( passwordEncoder.encode( dto.getPassword() ) );
        authUser.setRole( Role.ROLE_USER );
        authUser.setStatus(Status.ACTIVE);
        authUserDao.save( authUser );
    }

}
