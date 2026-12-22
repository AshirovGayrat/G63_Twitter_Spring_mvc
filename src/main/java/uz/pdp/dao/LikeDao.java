package uz.pdp.dao;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import uz.pdp.entity.Like;
import uz.pdp.mapper.CountMapper;

@Component
public class LikeDao {


    private final JdbcTemplate jdbcTemplate;

    public LikeDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }



    public void save(Like like){
        String sql = "insert into post_like ( user_id, post_id, created_at) values ( ?, ?, ? );";
        jdbcTemplate.update(sql, like.getUserId(), like.getPostId(), like.getCreatedAt());
    }


    public long getPostsLikeCount(Integer postId){
        try {
            String sql = "select count(*) as count from post_like where post_id = ?;";
            CountMapper count = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(CountMapper.class), postId);
            return count.getCount();
        }catch (EmptyResultDataAccessException e) {
            return 0;
        }
    }



}
