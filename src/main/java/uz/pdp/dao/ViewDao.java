package uz.pdp.dao;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import uz.pdp.entity.View;
import uz.pdp.mapper.CountMapper;

@Component
public class ViewDao {


    private final JdbcTemplate jdbcTemplate;

    public ViewDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(View view){
        String sql = "insert into post_view ( user_id, post_id, created_at) values ( ?, ?, ? );";
        jdbcTemplate.update(sql, view.getUserId(), view.getPostId(), view.getCreatedAt());
    }


    public long getPostsViewCount(Integer postId){
        try {
            String sql = "select count(*) as count from post_view where post_id = ?;";
            CountMapper count = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(CountMapper.class), postId);
            return count.getCount();
        }catch (EmptyResultDataAccessException e) {
            return 0;
        }
    }



}
