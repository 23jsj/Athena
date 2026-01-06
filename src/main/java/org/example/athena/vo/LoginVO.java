package org.example.athena.vo;


import lombok.Data;
import org.example.athena.entity.User;

@Data
public class LoginVO {
    private String token;
    private User userInfo;
}