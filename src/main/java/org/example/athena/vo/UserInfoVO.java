package org.example.athena.vo;


import lombok.Data;
import org.example.athena.entity.User;

import java.util.List;

@Data
public class UserInfoVO {
    private User user;
    private List<org.example.athena.entity.Menu> menus;
    private List<String> permissions;
}