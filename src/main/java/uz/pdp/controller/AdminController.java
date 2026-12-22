package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.dto.UserResponseDTO;
import uz.pdp.service.AdminService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {


    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users/list")
    public ModelAndView usersList(){
        List<UserResponseDTO> usersList = adminService.getUsersList();

        ModelAndView modelAndView = new ModelAndView("user_list");
        modelAndView.addObject("users", usersList);

        return modelAndView;
    }



    @GetMapping("/block/user/{id}")
    public String blockUser(@PathVariable("id") Integer id) {
        adminService.blockUser( id );
        return "redirect:/admin/users/list";
    }


    @GetMapping("/active/user/{id}")
    public String activeUser(@PathVariable("id") Integer id) {
        adminService.activeUser( id );
        return "redirect:/admin/users/list";
    }


}
