package org.example.athena.controller;

import org.example.athena.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.example.athena.dto.LoginDTO;
import org.example.athena.entity.User;
import org.example.athena.service.UserService;
import org.example.athena.vo.LoginVO;
import org.example.athena.vo.Result;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginDTO dto) {
        // 1. 验证用户名密码
        User user = userService.findByUsername(dto.getUsername());
        if (user == null || !passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            return Result.error("用户名或密码错误");
        }

        // 2. 生成JWT Token
        String token = JwtUtil.generateToken(user.getUsername());

        // 3. 返回
        LoginVO vo = new LoginVO();
        vo.setToken(token);
        vo.setUserInfo(user);
        return Result.success(vo);
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        return Result.success();
    }
}