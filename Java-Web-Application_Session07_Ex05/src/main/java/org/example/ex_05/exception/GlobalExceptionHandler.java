package org.example.ex_05.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleFileSizeException(IllegalStateException ex, Model model) {

        if (ex.getMessage() != null && ex.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("error", "File quá lớn! (Tối đa 10MB)");
            return "combo-form";
        }

        model.addAttribute("error", "Lỗi hệ thống!");
        return "combo-form";
    }
}
