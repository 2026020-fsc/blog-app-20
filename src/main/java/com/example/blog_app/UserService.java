package com.example.blog_app;

import java.util.Optional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean authenticate(String username, String password) {
        Optional<String> hash = userRepository.findPasswordHash(username);
        if (hash.isEmpty()) {
            return false;
        }
        return passwordEncoder.matches(password, hash.get());
    }

    // ─── 追加：パスワードをハッシュ化して新規登録するメソッド ───
    public boolean register(String username, String rawPassword) {
        // すでに同じユーザー名が登録されていないかチェック
        if (userRepository.existsByUsername(username)) {
            return false; // 重複している場合は登録失敗
        }

        // パスワードをハッシュ化（ここが一番重要な処理です！）
        String passwordHash = passwordEncoder.encode(rawPassword);

        // データベースに保存
        userRepository.save(username, passwordHash);
        return true;
    }
}