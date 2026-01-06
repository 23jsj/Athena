package org.example.athena.entity;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "sys_menu")
@Data
public class Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "parent_id")
    private Integer parentId = 0;

    @Column(name = "menu_name", nullable = false)
    private String menuName;

    @Column(name = "menu_type", nullable = false)
    private Integer menuType;

    private String path;
    private String component;
    private String perms;
    private String icon;
    private Integer sort = 0;

    @Column(columnDefinition = "tinyint default 1")
    private Integer visible = 1;

    @Column(name = "create_time")
    private Date createTime;
}