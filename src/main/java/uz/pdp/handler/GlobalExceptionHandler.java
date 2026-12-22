package uz.pdp.handler;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.dao.RegisterErrorDTO;
import uz.pdp.exceptions.UsernameAlreadyExistsException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ModelAndView usernameExistsHandleException(UsernameAlreadyExistsException ex) {
        ModelAndView modelAndView = new ModelAndView("register");
        modelAndView.addObject("username_error_message", ex.getMessage());
        return modelAndView;
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ModelAndView validationHandleException(MethodArgumentNotValidException ex) {

        List<FieldError> fieldErrors = ex.getFieldErrors();

        Map<String,String> map = new HashMap<>();
        for (FieldError fieldError : fieldErrors) {
            map.put( fieldError.getField() , fieldError.getDefaultMessage() );
        }

        RegisterErrorDTO registerErrorDTO = new RegisterErrorDTO();
        registerErrorDTO.setFullName(map.get("fullName"));
        registerErrorDTO.setUsername(map.get("username"));
        registerErrorDTO.setPassword(map.get("password"));

        ModelAndView modelAndView = new ModelAndView("register");
        modelAndView.addObject("errors",registerErrorDTO);

        return  modelAndView;
    }


}
