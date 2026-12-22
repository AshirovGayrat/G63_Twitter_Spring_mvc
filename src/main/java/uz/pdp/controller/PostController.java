package uz.pdp.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.service.PostService;

@Controller
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;


    @GetMapping("/add")
    public String postCreatePage() {
        return "post/post_create";
    }

    @PostMapping("/add")
    public String postCreate( @RequestParam("title") String title , @RequestParam("file") MultipartFile file) {
        postService.createPost( title, file );
        return "redirect:/home";
    }



    @GetMapping("/list") // "/posts/list"
    public ModelAndView listPosts() {
        ModelAndView mav = new ModelAndView("post/post_list");
        mav.addObject( "posts", postService.getAllPosts() );
        return mav;
    }


    @GetMapping("/post/{id}") // "/posts/list"
    public ModelAndView postById(@PathVariable("id") Integer id) {
        ModelAndView mav = new ModelAndView("post/post");
        mav.addObject( "post", postService.getPostById(id) );
        return mav;
    }

    @GetMapping("/post-from-like/{id}") // "/posts/list"
    public ModelAndView postFromLikeById(@PathVariable("id") Integer id) {
        ModelAndView mav = new ModelAndView("post/post");
        mav.addObject( "post", postService.getPostFromLikeById(id) );
        return mav;
    }


    @GetMapping("/image/{id}")
    public ResponseEntity<FileSystemResource>  getPostImage(@PathVariable("id") Integer id) {
        FileSystemResource resource = postService.getPostsImage(id);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("image/jpeg"))
                .body( resource );
    }



}
