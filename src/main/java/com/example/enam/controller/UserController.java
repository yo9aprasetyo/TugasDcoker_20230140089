package com.example.enam.controller;

import com.example.enam.model.User;
import com.example.enam.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // Login Page
    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {
        // Password sesuai NIM kamu
        if (username.equals("admin") && password.equals("20230140089")) {
            session.setAttribute("loggedIn", true);
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Username atau password salah!");
            return "login";
        }
    }

    // Home - Menampilkan data dari Database
    @GetMapping("/home")
    public String homePage(HttpSession session, Model model) {
        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/";
        }

        // Ambil semua data dari MySQL
        List<User> userList = userRepository.findAll();
        model.addAttribute("userList", userList);
        return "home";
    }

    // Form Page
    @GetMapping("/form")
    public String formPage(HttpSession session) {
        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/";
        }
        return "form";
    }

    // Submit Form - Menyimpan ke Database
    @PostMapping("/form")
    public String submitForm(@RequestParam String nama,
                             @RequestParam String nim,
                             @RequestParam String jenisKelamin,
                             @RequestParam String jurusan,
                             HttpSession session) {
        if (session.getAttribute("loggedIn") == null) {
            return "redirect:/";
        }

        // Simpan data baru ke Database
        // Sesuaikan urutan: nim, nama, jenisKelamin, jurusan (sesuai Model User)
        User newUser = new User(nim, nama, jenisKelamin, jurusan);
        userRepository.save(newUser);

        return "redirect:/home";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}