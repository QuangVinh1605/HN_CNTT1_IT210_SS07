package org.example.ex_04.controller;

import org.example.ex_04.model.Food;
import org.example.ex_04.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/food")
public class FoodController {

	@Autowired
	private FoodService foodService;
	@GetMapping("/add")
	public String showForm(Model model) {
		model.addAttribute("food", new Food());
		return "add-food";
	}
	@PostMapping("/add")
	public String addFood(
			@RequestParam String name,
			@RequestParam double price,
			@RequestParam String category,
			@RequestParam MultipartFile image,
			RedirectAttributes redirectAttributes
	) {

		String result = foodService.addFood(name, price, category, image);

		if (!result.equals("OK")) {
			redirectAttributes.addFlashAttribute("error", result);
			return "redirect:/food/add";
		}

		redirectAttributes.addFlashAttribute("success", "Thêm thành công!");
		redirectAttributes.addFlashAttribute("name", name);
		redirectAttributes.addFlashAttribute("price", price);
		redirectAttributes.addFlashAttribute("category", category);

		return "redirect:/food/detail";
	}
	@GetMapping("/detail")
	public String showDetail(Model model,
							 @ModelAttribute("name") String name,
							 @ModelAttribute("price") Double price,
							 @ModelAttribute("category") String category,
							 @ModelAttribute("success") String success) {

		model.addAttribute("name", name);
		model.addAttribute("price", price);
		model.addAttribute("category", category);
		model.addAttribute("success", success);

		return "food-detail";
	}
}
