package org.example.athena.service;



import org.example.athena.entity.Menu;

import java.util.List;

public interface MenuService {
    List<Menu> getMenusByRoleId(Integer roleId);
    List<String> getPermsByRoleId(Integer roleId);
}