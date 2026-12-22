package uz.pdp.service;

import org.springframework.stereotype.Component;
import uz.pdp.config.security.SessionUser;
import uz.pdp.dao.LikeDao;
import uz.pdp.entity.Like;

import java.time.LocalDateTime;

@Component
public class LikeService {


    private final SessionUser sessionUser;
    private final LikeDao likeDao;

    public LikeService(SessionUser sessionUser, LikeDao likeDao) {
        this.sessionUser = sessionUser;
        this.likeDao = likeDao;
    }

    public void createLike(Integer postId) {
        Like like = new Like();
        like.setPostId(postId);
        like.setUserId( sessionUser.getCurrentUser().getId() );
        like.setCreatedAt(LocalDateTime.now());
        likeDao.save(like);
    }


    public long getLikeCountByPostId(Integer id) {
        return likeDao.getPostsLikeCount(id);
    }

}
