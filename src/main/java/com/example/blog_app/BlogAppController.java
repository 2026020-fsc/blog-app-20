package com.example.blog_app;

import java.util.List;
import java.util.Optional;
import org.springframework.ui.Model;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class BlogAppController {
    private final BlogAppService blogAppService;

    public BlogAppController(BlogAppService blogAppService) {
        this.blogAppService = blogAppService;
    }

    @GetMapping("/home")
    public String blog(Model model) {
        List<Form> articles = blogAppService.findAll();
        model.addAttribute("articles", articles);
        return "home";
    }

    @GetMapping("/postedForm")
    public String form1(HttpSession session, RedirectAttributes redirectAttributes) {
        if (session.getAttribute("username") == null) {
            redirectAttributes.addFlashAttribute("message", "ログインしてください");
            return "redirect:/login";
        }
        return "postedForm";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @PostMapping("/postedForm")
    public String form2(@ModelAttribute BlogForm form, RedirectAttributes redirectAttributes) {
        blogAppService.add(form);
        redirectAttributes.addFlashAttribute("message", "「" + form.getTitle() + "」を投稿しました");
        return "redirect:/postResult";
    }

    @GetMapping("postResult")
    public String postResult() {
        return "postResult";
    }

    @GetMapping("/home/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Form> articleOpt = blogAppService.findById(id);
        if (articleOpt.isEmpty()) {
            return "redirect:/home";
        }
        model.addAttribute("article", articleOpt.get());
        return "detail";
    }

    @PostMapping("/articles/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<Form> articleOpt = blogAppService.findById(id);
        Form article = articleOpt.get();
        blogAppService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "「" + article.getTitle() + "」を削除しました");
        return "redirect:/deleteResult";
    }

    @GetMapping("deleteResult")
    public String deleteResult() {
        return "deleteResult";
    }

    @GetMapping("/articles/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Form> articleOpt = blogAppService.findById(id);
        if (articleOpt.isEmpty()) {
            return "redirect:/home";
        }
        Form article = articleOpt.get();

        BlogForm form = new BlogForm();
        form.setTitle(article.getTitle());
        form.setSentence(article.getSentence());
        model.addAttribute("blogForm", form);
        model.addAttribute("articleId", id);
        return "edit";
    }

    @PostMapping("/articles/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Form form, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("message", "「" + form.getTitle() + "」を更新しました");
        blogAppService.update(id, form.getTitle(), form.getSentence());
        return "redirect:/editResult";
    }

    @GetMapping("editResult")
    public String editResult() {
        return "editResult";
    }

    @GetMapping("/search")
    public String search(@RequestParam(defaultValue = "") String keyword, Model model) {
        model.addAttribute("articles", blogAppService.searchArticles(keyword));
        return "result";
    }
}