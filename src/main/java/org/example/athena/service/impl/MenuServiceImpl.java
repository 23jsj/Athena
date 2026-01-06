package org.example.athena.service.impl;


import lombok.RequiredArgsConstructor;
import org.example.athena.entity.Menu;
import org.example.athena.repository.MenuRepository;
import org.example.athena.service.MenuService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;

    @Override
    public List<Menu> getMenusByRoleId(Integer roleId) {
        return menuRepository.findMenusByRoleId(roleId);
    }

    @Override
    public List<String> getPermsByRoleId(Integer roleId) {
        return menuRepository.findPermsByRoleId(roleId);
    }
}