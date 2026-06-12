package com.example.blog_app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public class BlogAppRepository {
    private final JdbcClient jdbcClient;

    public BlogAppRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<Form> findAll() {
        return jdbcClient.sql("SELECT title, sentence, id FROM articles")
                .query(Form.class)
                .list();
    }

    public void save(Form form) {
        jdbcClient.sql("INSERT INTO articles (title, sentence) VALUES (?, ?)")
                .param(form.getTitle())
                .param(form.getSentence())
                .update();
    }

    public Optional<Form> findById(Long id) {
        return jdbcClient.sql("SELECT id, title, sentence FROM articles WHERE id = :id")
                .param("id", id)
                .query(Form.class)
                .optional();
    }

    public void deleteById(Long id) {
        jdbcClient.sql("DELETE FROM articles WHERE id = :id")
                .param("id", id)
                .update();
    }

    public void update(Long id, String title, String sentence) {
        jdbcClient.sql("UPDATE articles SET title = :title, sentence = :sentence WHERE id = :id")
                .param("title", title)
                .param("sentence", sentence)
                .param("id", id)
                .update();
    }

    // public Optional<Form> findById(Long id) {
    // return jdbcClient.sql("SELECT id, title, sentence FROM articles WHERE id =
    // :id")
    // .param("id", id)
    // .query(Form.class)
    // .optional();
    // }

    public List<Form> searchArticles(String keyword) {
        return jdbcClient.sql("SELECT title, sentence, id FROM articles WHERE title LIKE :keyword")
                .param("keyword", "%" + keyword + "%")
                .query(Form.class)
                .list();
    }
}
