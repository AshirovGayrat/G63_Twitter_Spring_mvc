package uz.pdp.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import uz.pdp.entity.Post;
import uz.pdp.mapper.PostMapper;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PostDao {


    private final JdbcTemplate jdbcTemplate;


    public void save(Post post) {
        String sql = "insert into post (title, created_at, original_name, generated_name, mimetype, user_id) values (? ,? ,? ,? ,?, ?);";
        jdbcTemplate.update( sql, post.getTitle(), post.getCreatedAt(), post.getOriginalName(), post.getGeneratedName(), post.getMimeType(), post.getUserId() );
    }


    public List<PostMapper> findAll() {
        String sql = "select p.id, p.title, p.created_at, a.username from auth_user a inner join post p on a.id = p.user_id;";
        return jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(PostMapper.class));
    }

    public PostMapper findPostMapperById(Integer id) {
        String sql = "select p.id, p.title, p.created_at, a.username from auth_user a inner join post p on a.id = p.user_id where p.id = ?;";
        return jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(PostMapper.class), id);
    }

    public Optional<Post> findById(Integer postId) {
        try {
            String sql = "select * from post where id = ?;";
            Post post = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Post.class), postId);
            return Optional.of(post);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }


}
