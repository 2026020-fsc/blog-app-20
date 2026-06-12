package com.example.blog_app;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute LoginForm form, HttpSession session,
            RedirectAttributes redirectAttributes) {
        if (userService.authenticate(form.getUsername(), form.getPassword())) {
            session.setAttribute("username", form.getUsername());
            redirectAttributes.addFlashAttribute("message", "ログインしました");
            return "redirect:/postedForm";
        }
        redirectAttributes.addFlashAttribute("message", "ユーザー名かパスワードが違います");
        return "redirect:/login";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/home";
    }

    // ─── 追加：新規登録画面の表示 ───
    @GetMapping("/register")
    public String registerForm() {
        return "register"; // register.html を表示
    }

    // ─── 追加：新規登録の実行処理 ───
    @PostMapping("/register")
    public String register(@ModelAttribute LoginForm form, RedirectAttributes redirectAttributes) {
        // バリデーション（簡易的な未入力チェック）
        if (form.getUsername().isBlank() || form.getPassword().isBlank()) {
            redirectAttributes.addFlashAttribute("message", "ユーザー名とパスワードを入力してください");
            return "redirect:/register";
        }

        // 登録処理の呼び出し
        if (userService.register(form.getUsername(), form.getPassword())) {
            redirectAttributes.addFlashAttribute("message", "ユーザー登録が完了しました。ログインしてください。");
            return "redirect:/login"; // 成功したらログイン画面へ
        } else {
            redirectAttributes.addFlashAttribute("message", "そのユーザー名はすでに使用されています");
            return "redirect:/register"; // 失敗したら登録画面へ戻る
        }
    }

    @GetMapping("/admin/management")
    public String admin() {
        return "/admin/management";
    }
    
}