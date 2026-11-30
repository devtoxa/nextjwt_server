package com.example.nextjwt_server.service;

import com.example.nextjwt_server.controller.LoginRequest;
import com.example.nextjwt_server.controller.SignupRequest;
import com.example.nextjwt_server.entity.User;
import com.example.nextjwt_server.jwt.JwtUtil;
import com.example.nextjwt_server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private  final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    //회원가입
    public void singup(SignupRequest dto) {
        //이메일 중복확인
        if(userRepository.existsByEmail(dto.email())){
           throw  new IllegalArgumentException("이미 가입된 이메일입니다.");
        }

        //dto(SignupRequest)   --> entity(User)
        User user  = User.builder()
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password()))
                .name(dto.name())
                .role("ROLE_USER")
                .build();
        userRepository.save(user);
    }

   //로그인
    public String login(LoginRequest dto) {
        //dto ==> entity User
        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(()->new IllegalArgumentException("가입 되지 않은 이메일입니다."));
        //비번 오류
        if(!passwordEncoder.matches(dto.password(), user.getPassword())){
            throw  new IllegalArgumentException("비밀 번호가 일치하지 않습니다.");
        }
        return  jwtUtil.createToken(user.getEmail(), user.getRole());


    }
}
