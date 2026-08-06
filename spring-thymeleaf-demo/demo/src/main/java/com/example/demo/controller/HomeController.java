package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        String studentName = "อนัตตา โยคาพจร";
        String studentId = "673380429-4";
        model.addAttribute("studentName", studentName);
        model.addAttribute("studentId", studentId);
        return "home"; // ไม่ใช่ path ไฟล์ แค่ "ชื่อ view" เชิงตรรกะเท่านั้น
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("studentName", "อนัตตา โยคาพจร");
        model.addAttribute("studentId", "673380429-4");
        model.addAttribute("bio", "นักศึกษาสาขาวิชาวิทยาการคอมพิวเตอร์");
        return "about"; // คืนค่าชื่อ view เป็น "about"
    }
}


