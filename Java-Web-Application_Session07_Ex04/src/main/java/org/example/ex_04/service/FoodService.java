package org.example.ex_04.service;

import org.example.ex_04.model.Food;
import org.example.ex_04.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    public String addFood(String name, double price, String category, MultipartFile file) {

        if (file.isEmpty()) return "Chưa chọn ảnh";

        String originalName = file.getOriginalFilename();

        if (originalName == null ||
                !(originalName.endsWith(".jpg") ||
                        originalName.endsWith(".png") ||
                        originalName.endsWith(".jpeg"))) {
            return "Sai định dạng ảnh";
        }

        if (price < 0) return "Giá không hợp lệ";
        String newFileName = System.currentTimeMillis() + "_" + originalName;

        String uploadDir = "C:/RikkeiFood_Temp/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String filePath = uploadDir + newFileName;

        try {
            file.transferTo(new File(filePath));
        } catch (IOException e) {
            e.printStackTrace();
            return "Lỗi lưu file";
        }

        Food food = new Food(name, price, category, filePath);
        foodRepository.save(food);

        return "OK";
    }
}

