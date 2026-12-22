package uz.pdp.dao;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import uz.pdp.entity.AuthUser;

import java.util.List;
import java.util.Optional;

@Component
public class AuthUserDao {


    private final JdbcTemplate jdbcTemplate;

    public AuthUserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(AuthUser user) {
        String sql = "insert into auth_user (full_name, username, password, role, status) values (?, ?, ?, ?, ?);";
        jdbcTemplate.update( sql, user.getFullName(), user.getUsername(), user.getPassword(), user.getRole().name(), user.getStatus().name() );
    }


    public Optional<AuthUser> findByUsername(String username) {
        String sql = "select * from auth_user where username = ?;";
        try {
            AuthUser authUser = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(AuthUser.class), username);
            return Optional.of(authUser);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }


    public List<AuthUser> findAllUsers() {
        return jdbcTemplate.query( "select * from auth_user where role = ? order by id", BeanPropertyRowMapper.newInstance(AuthUser.class), "ROLE_USER" );
    }


    public void changeStatusById(Integer id, String status) {
        String sql = "update auth_user set status=? where id=?;";
        jdbcTemplate.update( sql, status , id );
    }


}
