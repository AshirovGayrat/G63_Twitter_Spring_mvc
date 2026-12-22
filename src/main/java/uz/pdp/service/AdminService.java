package uz.pdp.service;

import org.springframework.stereotype.Component;
import uz.pdp.dao.AuthUserDao;
import uz.pdp.dto.UserResponseDTO;
import uz.pdp.entity.AuthUser;

import java.util.List;

@Component
public class AdminService {


    private final AuthUserDao authUserDao;

    public AdminService(AuthUserDao authUserDao) {
        this.authUserDao = authUserDao;
    }

    public List<UserResponseDTO> getUsersList(){
        return authUserDao.findAllUsers().stream().map( this::toDTO ).toList();
    }


    public UserResponseDTO toDTO(AuthUser u) {
        return new UserResponseDTO( u.getId(), u.getFullName(), u.getUsername(), u.getStatus().name() );
    }


    public void blockUser(Integer id) {
        authUserDao.changeStatusById(id, "BLOCKED");
    }

    public void activeUser(Integer id) {
        authUserDao.changeStatusById(id, "ACTIVE");
    }


}
