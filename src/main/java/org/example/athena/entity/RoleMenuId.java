package org.example.athena.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 * RoleMenu复合主键类
 * 必须实现Serializable接口
 */
@Embeddable
@Data
@EqualsAndHashCode
public class RoleMenuId implements Serializable {

    private Integer roleId;

    private Integer menuId;

    public RoleMenuId() {
    }

    public RoleMenuId(Integer roleId, Integer menuId) {
        this.roleId = roleId;
        this.menuId = menuId;
    }

    // 推荐重写equals和hashCode方法
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RoleMenuId that = (RoleMenuId) o;
        return Objects.equals(roleId, that.roleId) &&
                Objects.equals(menuId, that.menuId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(roleId, menuId);
    }
}