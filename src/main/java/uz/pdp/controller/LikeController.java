package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import uz.pdp.service.LikeService;

@Controller
public class LikeController {

    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }

    @GetMapping("/like/{id}")
    public String like(@PathVariable("id") Integer id) {
        likeService.createLike(id);
        return "redirect:/posts/post-from-like/" + id;
    }


}
