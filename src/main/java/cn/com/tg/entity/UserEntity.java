package cn.com.tg.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.entity.BaseEntity;
import cn.hutool.core.date.DateTime;
import lombok.Data;

/**
 * 用户表实体
 *
 * @author jose
 */
@Entity
@Table(name = "admin_user")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class UserEntity extends BaseEntity {

    /**
     * 账户名
     * */
    @Column(name = "userName")
    private String userName;

    /**
     * 密码
     * */
    @Column(name = "password")
    private String password;

    /**
     * 手机号
     * */
    @Column(name = "phone")
    private String phone;

    /**
     * 用户名
     * */
    @Column(name = "accountName")
    private String accountName;

    /**
     * 账户类型 1 部门用户  2 企业用户
     * */
    @Column(name = "userType")
    private Integer userType;

    /**
     * 企业id
     * */
    @Column(name = "enterpriseId")
    private Integer enterpriseId;

    /**
     * 角色id
     * */
    @Column(name = "roleId")
    private Integer roleId;

    /**
     * 部门id
     * */
    @Column(name = "departmentId")
    private Integer departmentId;

//    /**
//     * 最后登录时间
//     * */
//    @Column(name = "lastLoginTime")
//    private Date lastLoginTime;

    /**
     * token
     * */
    private String accessToken;

    /**
     * 部门名称
     * */
    private String departmentName;

    /**
     * 企业名称
     * */
    private String enterpriseName;
}
