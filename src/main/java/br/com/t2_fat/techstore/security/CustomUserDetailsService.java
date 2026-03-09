package br.com.t2_fat.techstore.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Override
    public User loadUserByUsername(String username)
            throws UsernameNotFoundException {
        if(username.equals("admin")){
            return new User("admin",
                "$2a$10$7J5N1F4p/w2S5Lq7W6x9Oe0sQjI5Kz7Q3T/9Y5z6x7v8b9n0m1q2a", // admin123
                List.of(() -> "ROLE_ADMIN"));
        }
        if(username.equals("cliente")){
            return new User("cliente",
                "$2a$10$7J5N1F4p/w2S5Lq7W6x9Oe0sQjI5Kz7Q3T/9Y5z6x7v8b9n0m1q2b", // cliente123
                List.of(() -> "ROLE_CLIENTE"));
        }
        throw new UsernameNotFoundException("Usuário não encontrado");
    }
}