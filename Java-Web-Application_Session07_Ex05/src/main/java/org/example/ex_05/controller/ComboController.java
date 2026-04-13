package org.example.ex_05.controller;

import org.example.ex_05.service.ComboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/combo")
public class ComboController {

    @Autowired
    private ComboService comboService;

    @GetMapping("/add")
    public String showForm() {
        return "combo-form";
    }

    @PostMapping("/add")
    public String addCombo(
            @RequestParam(value = "items", required = false) List<String> items,
            @RequestParam("banner") MultipartFile banner,
            Model model
    ) {

        String result = comboService.saveCombo(items, banner);

        if (!result.equals("OK")) {
            model.addAttribute("error", result);
            return "combo-form";
        }

        model.addAttribute("success", "Tạo combo thành công!");
        return "combo-form";
    }
}
