package com.example.blog_app;

import java.util.List;
import java.util.Optional;

import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

@Service
public class BlogAppService {
    private final BlogAppRepository blogAppRepository;

    public BlogAppService(BlogAppRepository blogAppRepository) {
        this.blogAppRepository = blogAppRepository;
    }

    public List<Form> findAll() {
        return blogAppRepository.findAll();
    }

    public void add(BlogForm form) {
        if (form.getTitle() == null || form.getTitle().isEmpty()) {
            throw new IllegalArgumentException("タイトルを入力してください");
        }
        blogAppRepository.save(new Form(form.getTitle(), form.getSentence(), null));
    }

    public Optional<Form> findById(Long id) {
        return blogAppRepository.findById(id);
    }

    public void deleteById(Long id) {
        blogAppRepository.deleteById(id);
    }

    public void update(Long id, String title, String sentence) {
        blogAppRepository.update(id, title, sentence);
    }

    public List<Form> searchArticles(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return blogAppRepository.findAll();
        }
        return blogAppRepository.searchArticles(keyword);
    }
}
