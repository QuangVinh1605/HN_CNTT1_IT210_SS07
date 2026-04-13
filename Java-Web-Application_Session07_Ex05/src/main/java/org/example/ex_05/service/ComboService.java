package org.example.ex_05.service;

import org.example.ex_05.model.Combo;
import org.example.ex_05.repository.ComboRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class ComboService {

    @Autowired
    private ComboRepository comboRepository;

    public String saveCombo(List<String> items, MultipartFile file) {

        if (items == null || items.size() < 2) {
            return "Combo phải có ít nhất 2 món!";
        }

        if (file.isEmpty()) {
            return "Chưa chọn banner!";
        }

        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        String uploadDir = "C:/RikkeiFood_Temp/";

        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String path = uploadDir + fileName;

        try {
            file.transferTo(new File(path));
        } catch (IOException e) {
            e.printStackTrace();
            return "Lỗi lưu file";
        }

        Combo combo = new Combo(items, path);
        comboRepository.save(combo);

        System.out.println("=== COMBO ===");
        System.out.println("{");
        System.out.println("  \"items\": " + items + ",");
        System.out.println("  \"banner\": \"" + path + "\"");
        System.out.println("}");

        return "OK";
    }
}
