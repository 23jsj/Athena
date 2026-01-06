package org.example.athena.controller;



import lombok.RequiredArgsConstructor;
import org.example.athena.entity.User;
import org.example.athena.service.MenuService;
import org.example.athena.service.UserService;
import org.example.athena.util.JwtUtil;
import org.example.athena.vo.Result;
import org.example.athena.vo.UserInfoVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final MenuService menuService;
    // 注意：这里已经去掉了 jwtUtil 的注入，这是正确的

    @GetMapping("/info")
    public Result<UserInfoVO> getUserInfo(HttpServletRequest request) {
        // 1. 从Token中获取用户名
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Result.error("Token无效");
        }

        String token = authHeader.substring(7);
        // 使用静态方法
        String username = JwtUtil.getUsernameFromToken(token);

        if (username == null) {
            return Result.error("Token无效或已过期");
        }

        // 2. 查询用户信息
        User user = userService.findByUsername(username);
        if (user == null) {
            return Result.error("用户不存在");
        }

        // 3. 查询用户菜单权限
        List<org.example.athena.entity.Menu> menus = menuService.getMenusByRoleId(user.getRoleId());

        // 4. 构建响应
        UserInfoVO vo = new UserInfoVO();
        vo.setUser(user);
        vo.setMenus(menus);
        vo.setPermissions(menuService.getPermsByRoleId(user.getRoleId()));

        return Result.success(vo);
    }
}