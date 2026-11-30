package com.example.nextjwt_server.controller;

import com.example.nextjwt_server.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class HomeController {
    private  final AuthService authService;
    //회원가입
    @PostMapping("/signup")
    public  ResponseEntity<String> signup(@RequestBody SignupRequest request){
        authService.singup(request);
        return ResponseEntity.ok("회원 가입 완료!!");
    }
    //로그인
    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request){
       String token =  authService.login(request);
       return  ResponseEntity.ok(new TokenResponse(token));

    }
    @GetMapping("/me")
    public  ResponseEntity<String> getMyInfo(@AuthenticationPrincipal UserDetails userDetails){
        return  ResponseEntity.ok("현재 로그인한 유저 : "+ userDetails.getUsername());
    }
}
