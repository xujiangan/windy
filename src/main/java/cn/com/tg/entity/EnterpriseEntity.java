package cn.com.tg.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import cn.com.tg.base.entity.BaseEntity;
import cn.com.tg.utils.PropertiesUtil;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * 企业表实体
 *
 * @author jose
 */
@Entity
@Table(name = "enterprise")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "fieldHandler"})
@Data
public class EnterpriseEntity extends BaseEntity {

    /**
     * 企业名
     */
    @Column(name = "ename")
    private String ename;

    /**
     * 法人名称
     */
    @Column(name = "userName")
    private String userName;

    /**
     * 联系方式
     */
    @Column(name = "contact")
    private String contact;

    /**
     * 企业机构代码
     */
    @Column(name = "codeNum")
    private String codeNum;

    /**
     * 地址
     */
    @Column(name = "address")
    private String address;
}
