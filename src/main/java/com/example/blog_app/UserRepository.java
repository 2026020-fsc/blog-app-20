package com.example.blog_app;

import java.util.Optional;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    private final JdbcClient jdbcClient;

    public UserRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Optional<String> findPasswordHash(String username) {
        return jdbcClient.sql("SELECT password_hash FROM users WHERE username = :username")
                .param("username", username)
                .query(String.class)
                .optional();
    }

    // ─── 追加：ユーザーを新規登録するメソッド ───
    public void save(String username, String passwordHash) {
        jdbcClient.sql("INSERT INTO users (username, password_hash) VALUES (:username, :passwordHash)")
                .param("username", username)
                .param("passwordHash", passwordHash)
                .update();
    }

    // ─── 追加：ユーザー名の重複チェック用 ───
    public boolean existsByUsername(String username) {
        Integer count = jdbcClient.sql("SELECT COUNT(*) FROM users WHERE username = :username")
                .param("username", username)
                .query(Integer.class)
                .single();
        return count > 0;
    }
}