package uz.pdp.service;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.config.security.SessionUser;
import uz.pdp.dao.PostDao;
import uz.pdp.dao.ViewDao;
import uz.pdp.dto.PostResponseDTO;
import uz.pdp.entity.Post;
import uz.pdp.entity.View;
import uz.pdp.exceptions.ItemNotFoundException;
import uz.pdp.mapper.PostMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PostService {

    private final PostDao postDao;
    private final SessionUser sessionUser;
    private final ViewDao viewDao;
    private final LikeService likeService;


    private Path filePath = Path.of("/Users/ashirov/IdeaProjects/g63/files");




    public void createPost(String title, MultipartFile file) {

        String originalFilename = file.getOriginalFilename();
        String newName = UUID.randomUUID() + "." + StringUtils.getFilenameExtension(originalFilename);
        try {
            Files.copy( file.getInputStream(), filePath.resolve( newName ), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
        }


        Post post = new Post();
        post.setTitle( title );
        post.setUserId( sessionUser.getCurrentUser().getId() );
        post.setCreatedAt(LocalDateTime.now());
        post.setGeneratedName(newName);
        post.setOriginalName( originalFilename );
        post.setMimeType( file.getContentType() );

        postDao.save(post);
    }




    public List<PostResponseDTO> getAllPosts() {
        return postDao.findAll().stream().map(this::toDTO).toList();
    }



    public PostResponseDTO toDTO(PostMapper post) {
        int viewCount = (int) viewDao.getPostsViewCount( post.getId() );
        int likeCount = (int) likeService.getLikeCountByPostId(post.getId());
        return new PostResponseDTO( post.getId(), post.getTitle(), post.getUsername(), post.getCreatedAt(), viewCount, likeCount );
    }



    public FileSystemResource getPostsImage( Integer postId ) {
        Optional<Post> optional = postDao.findById(postId);

        if (optional.isEmpty() ) {
            throw new ItemNotFoundException("Post image not found");
        }
        Post post = optional.get();
        return new FileSystemResource( filePath.resolve(post.getGeneratedName()) );
    }


    public PostResponseDTO getPostById(Integer id) {

        PostMapper postMapper = postDao.findPostMapperById(id);
        PostResponseDTO dto = toDTO(postMapper);

        View view = new View();
        view.setCreatedAt(LocalDateTime.now());
        view.setUserId( sessionUser.getCurrentUser().getId() );
        view.setPostId( id );
        viewDao.save(view);

        return dto;
    }


    public PostResponseDTO getPostFromLikeById(Integer id) {
        PostMapper postMapper = postDao.findPostMapperById(id);
        PostResponseDTO dto = toDTO(postMapper);
        return dto;
    }

}
