package org.example.athena.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.persistence.*;
import java.util.Date;

/**
 * 角色菜单关联表
 */
@Entity
@Table(name = "sys_role_menu")
@Data
@NoArgsConstructor
@AllArgsConstructor
@IdClass(RoleMenuId.class)  // 指定复合主键类
public class RoleMenu {

    @Id
    @Column(name = "role_id")
    private Integer roleId;

    @Id
    @Column(name = "menu_id")
    private Integer menuId;

    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "create_user")
    private Integer createUser;

    // 可选：如果需要建立实体关系
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", insertable = false, updatable = false)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_id", insertable = false, updatable = false)
    private Menu menu;
}