package org.example.athena.entity;

import lombok.Data;
import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "sys_role")
@Data
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false)  // 对应数据库的 name 字段
    private String name;  // 修改：roleName -> name

    @Column(name = "code", unique = true, nullable = false)  // 对应数据库的 code 字段
    private String code;  // 修改：roleKey -> code

    private String description;

    @Column(columnDefinition = "tinyint default 1")
    private Integer status = 1;

    @Column(name = "create_time")
    private Date createTime;

    @Column(name = "update_time")
    private Date updateTime;
}