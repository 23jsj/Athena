package org.example.athena.repository;



import org.example.athena.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Integer> {

    // 查找所有可见的菜单，按排序字段排序
    List<Menu> findByVisibleOrderBySortAsc(Integer visible);

    // 根据角色ID查找菜单
    @Query(value = "SELECT m.* FROM sys_menu m " +
            "INNER JOIN sys_role_menu rm ON m.id = rm.menu_id " +
            "WHERE rm.role_id = :roleId AND m.visible = 1 " +
            "ORDER BY m.sort", nativeQuery = true)
    List<Menu> findMenusByRoleId(@Param("roleId") Integer roleId);

    // 根据角色ID查找权限标识
    @Query(value = "SELECT m.perms FROM sys_menu m " +
            "INNER JOIN sys_role_menu rm ON m.id = rm.menu_id " +
            "WHERE rm.role_id = :roleId AND m.perms IS NOT NULL AND m.perms != ''",
            nativeQuery = true)
    List<String> findPermsByRoleId(@Param("roleId") Integer roleId);

    // 根据父菜单ID查找子菜单
    List<Menu> findByParentIdOrderBySortAsc(Integer parentId);
}